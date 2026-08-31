import { defineConfig } from 'vite';
import react from '@vitejs/plugin-react';

export default defineConfig({
  plugins: [react()],
  server: {
<<<<<<< HEAD
    port: 5173,
=======
    port: 3000,
    open: true,
>>>>>>> 14080663157351ab005a04f65e97a7b6a262b4f6
    proxy: {
      '/api': {
        target: 'http://localhost:8080',
        changeOrigin: true,
<<<<<<< HEAD
      },
    },
  },
=======
        secure: false,
      }
    }
  }
>>>>>>> 14080663157351ab005a04f65e97a7b6a262b4f6
});
