export interface Tender {
  id?: number;
  tenderNumber: string;
  title: string;
  description?: string;
  category: string;
  createdDate: string;
  closingDate: string;
  status: string;
  items?: TenderItem[];
  createdAt?: string;
  updatedAt?: string;
}

export interface TenderItem {
  id?: number;
  tenderId: number;
  itemCode: string;
  itemName: string;
  description?: string;
  unit: string;
  quantity: number;
  rate: number;
  totalAmount: number;
  specification: string;
  category: string;
  createdAt?: string;
  updatedAt?: string;
}

export type UserRole = 'USER' | 'ADMIN';

export interface LoginRequest {
  username: string;
  password: string;
}

export interface AuthResponse {
  accessToken: string;
  tokenType: string;
  username: string;
  role: UserRole;
  expiresIn: number;
}

export interface AuthUser {
  username: string;
  role: UserRole;
}

