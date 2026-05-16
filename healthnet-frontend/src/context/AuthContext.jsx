import { createContext, useContext, useState, useEffect } from 'react';
const AuthContext = createContext();
export function AuthProvider({ children }){
  const [user, setUser] = useState(()=>{
    const raw = localStorage.getItem('user');
    return raw ? JSON.parse(raw) : null;
  });
  const login = (data)=>{
    localStorage.setItem('token', data.token);
    localStorage.setItem('user', JSON.stringify(data));
    setUser(data);
  };
  const logout = ()=>{
    localStorage.removeItem('token'); localStorage.removeItem('user'); setUser(null);
  };
  return <AuthContext.Provider value={{user,login,logout}}>{children}</AuthContext.Provider>;
}
export const useAuth = ()=>useContext(AuthContext);
