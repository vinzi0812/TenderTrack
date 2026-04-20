# TenderTrack Frontend

React + TypeScript UI for TenderTrack - Tender Management System

## Prerequisites

- Node.js 16+
- npm 7+

## Project Structure

```
frontend/
├── src/
│   ├── components/         # React components
│   │   ├── TenderList.tsx
│   │   └── TenderItemList.tsx
│   ├── services/           # API integration
│   │   └── api.ts
│   ├── types/              # TypeScript types
│   │   └── index.ts
│   ├── App.tsx             # Main app component
│   ├── App.css             # App styles
│   ├── main.tsx            # Entry point
│   ├── index.css           # Global styles
│   └── vite-env.d.ts       # Vite types
├── public/                 # Static assets
├── index.html              # HTML template
├── package.json            # Dependencies
├── tsconfig.json           # TypeScript config
├── tsconfig.node.json      # TypeScript config for build tools
├── vite.config.ts          # Vite configuration
└── .eslintrc.cjs           # ESLint configuration
```

## Getting Started

### 1. Install Dependencies

```bash
npm install
```

### 2. Start Development Server

```bash
npm run dev
```

The app will be available at `http://localhost:5173`

### 3. Build for Production

```bash
npm run build
```

Output will be in the `dist/` directory

### 4. Preview Production Build

```bash
npm run preview
```

## Available Scripts

- `npm run dev` - Start development server with hot reload
- `npm run build` - Build for production
- `npm run preview` - Preview production build locally
- `npm run lint` - Run ESLint

## Features

### Current Features

- ✅ List all tenders
- ✅ View tender items with rate comparison
- ✅ Search functionality
- ✅ Filter by category
- ✅ Responsive design
- ✅ Modern UI with Tailwind-inspired styling

### Planned Features

- 🔲 User authentication
- 🔲 Create/Edit tender forms
- 🔲 Advanced filtering and sorting
- 🔲 Export to CSV/PDF
- 🔲 Tender analytics dashboard
- 🔲 Rate trend analysis
- 🔲 Mobile app

## Components

### TenderList
Displays all tenders in a table format.

```tsx
import TenderList from './components/TenderList';

<TenderList />
```

### TenderItemList
Displays tender items for a selected category with rate comparison and sorting.

```tsx
import TenderItemList from './components/TenderItemList';

<TenderItemList />
```

## API Integration

The `services/api.ts` file provides wrapper functions for all backend API calls:

```tsx
import { tenderAPI, tenderItemAPI } from './services/api';

// Tender API
await tenderAPI.getAllTenders();
await tenderAPI.getTenderById(1);
await tenderAPI.createTender(tenderData);
await tenderAPI.searchByKeyword('keyword');

// Tender Item API
await tenderItemAPI.getItemsByTenderId(1);
await tenderItemAPI.findByCategory('category');
await tenderItemAPI.findByRateRange(100, 1000);
```

## Environment Variables

Create a `.env` file in the root directory:

```env
VITE_API_BASE_URL=http://localhost:8080/api
```

Access in code:

```tsx
const apiUrl = import.meta.env.VITE_API_BASE_URL;
```

## Styling

The project uses CSS with a modern color scheme:

- Primary Color: `#667eea` (Indigo)
- Secondary Color: `#764ba2` (Purple)
- Background: Light theme with dark accents

### CSS Structure

- `index.css` - Global styles and reset
- `App.css` - Component styles

## TypeScript

All components are fully typed with TypeScript for better development experience.

### Type Definitions

See `types/index.ts` for available types:

```typescript
export interface Tender {
  id?: number;
  tenderNumber: string;
  title: string;
  // ... more properties
}

export interface TenderItem {
  id?: number;
  tenderId: number;
  itemCode: string;
  // ... more properties
}
```

## Browser Support

- Chrome (latest)
- Firefox (latest)
- Safari (latest)
- Edge (latest)

## Development Tips

1. **Hot Module Replacement (HMR)**: Changes to components automatically reload
2. **TypeScript Strict Mode**: Enabled for type safety
3. **ESLint**: Configured for React + TypeScript best practices
4. **CORS**: Handled via proxy in vite.config.ts

## API Proxy Configuration

The Vite development server is configured to proxy API requests to the backend:

```typescript
// vite.config.ts
proxy: {
  '/api': {
    target: 'http://localhost:8080',
    changeOrigin: true,
  }
}
```

This allows API calls to use relative paths:

```typescript
// Will proxy to http://localhost:8080/api/v1/tenders
fetch('/api/v1/tenders')
```

## Performance Optimization

- Lazy loading of routes (when React Router is fully integrated)
- Component code splitting
- Production build optimization with Vite

## Testing (To be Added)

```bash
npm run test
```

## Deployment

### Vercel (Recommended)

```bash
npm install -g vercel
vercel
```

### Netlify

```bash
npm install -g netlify-cli
netlify deploy --prod
```

### Docker

```dockerfile
# Build stage
FROM node:18-alpine AS build
WORKDIR /app
COPY package*.json ./
RUN npm ci
COPY . .
RUN npm run build

# Serve stage
FROM node:18-alpine
WORKDIR /app
RUN npm install -g serve
COPY --from=build /app/dist ./dist
EXPOSE 3000
CMD ["serve", "-s", "dist", "-l", "3000"]
```

## Troubleshooting

### Port already in use

```bash
# Change port in vite.config.ts
server: {
  port: 3000
}
```

### API calls failing

1. Ensure backend is running on `http://localhost:8080`
2. Check browser console for CORS errors
3. Verify API endpoints in `services/api.ts`

### TypeScript errors

Run type check:

```bash
npx tsc --noEmit
```

## Dependencies

- **react@18.2.0** - UI framework
- **react-dom@18.2.0** - React DOM renderer
- **react-router-dom@6.18.0** - Client-side routing
- **axios@1.6.0** - HTTP client
- **vite@5.0.0** - Build tool
- **typescript@5.2.2** - Type checking

## Contributing

1. Follow the existing code style
2. Use TypeScript for type safety
3. Keep components small and reusable
4. Write meaningful commit messages

## License

Proprietary

## Support

- Backend API: `localhost:8080/api`
- Development Server: `localhost:5173`
- Backend README: `../backend/README.md`
- Setup Guide: `../SETUP_GUIDE.md`

