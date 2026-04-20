import { createContext, ReactNode, useContext, useMemo, useState } from 'react';
import { authAPI, setAuthToken } from '../services/api';
import { AuthUser, LoginRequest, UserRole } from '../types';

interface AuthContextValue {
  user: AuthUser | null;
  isAuthenticated: boolean;
  login: (credentials: LoginRequest) => Promise<void>;
  logout: () => void;
  hasRole: (roles: UserRole[]) => boolean;
}

const AuthContext = createContext<AuthContextValue | undefined>(undefined);

const getStoredUser = (): AuthUser | null => {
  const raw = localStorage.getItem('authUser');
  if (!raw) {
    return null;
  }

  try {
    return JSON.parse(raw) as AuthUser;
  } catch {
    localStorage.removeItem('authUser');
    return null;
  }
};

export function AuthProvider({ children }: { children: ReactNode }) {
  const [user, setUser] = useState<AuthUser | null>(getStoredUser());

  const login = async (credentials: LoginRequest) => {
    const response = await authAPI.login(credentials);
    const authUser: AuthUser = {
      username: response.data.username,
      role: response.data.role,
    };

    setAuthToken(response.data.accessToken);
    localStorage.setItem('authUser', JSON.stringify(authUser));
    setUser(authUser);
  };

  const logout = () => {
    setAuthToken(null);
    localStorage.removeItem('authUser');
    setUser(null);
  };

  const hasRole = (roles: UserRole[]) => {
    if (!user) {
      return false;
    }
    return roles.includes(user.role);
  };

  const value = useMemo(
    () => ({
      user,
      isAuthenticated: !!user,
      login,
      logout,
      hasRole,
    }),
    [user]
  );

  return <AuthContext.Provider value={value}>{children}</AuthContext.Provider>;
}

export function useAuth() {
  const context = useContext(AuthContext);
  if (!context) {
    throw new Error('useAuth must be used within AuthProvider');
  }
  return context;
}

