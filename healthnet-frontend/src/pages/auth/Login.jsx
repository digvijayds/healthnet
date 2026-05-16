import { useState } from 'react';
import { useNavigate, Link } from 'react-router-dom';
import { AuthAPI } from '../../api/endpoints.js';
import { useAuth } from '../../context/AuthContext.jsx';
import { homeFor } from '../../utils/roles.js';
import Input from '../../components/ui/Input.jsx';
import Button from '../../components/ui/Button.jsx';

export default function Login(){
  const [email,setEmail]=useState('admin@healthnet.gov');
  const [password,setPassword]=useState('Admin@123');
  const [err,setErr]=useState('');
  const { login } = useAuth();
  const nav = useNavigate();
  const submit = async (e)=>{ e.preventDefault(); setErr('');
    try { const { data } = await AuthAPI.login({ email, password }); login(data); nav(homeFor(data.role)); }
    catch(e){ setErr(e?.response?.data?.error || 'Login failed'); }
  };
  return (
    <div className="min-h-screen flex items-center justify-center">
      <form onSubmit={submit} className="bg-white p-8 rounded-xl shadow w-96 space-y-4">
        <h1 className="text-2xl font-bold text-emerald-700">HealthNet Login</h1>
        <Input label="Email" value={email} onChange={e=>setEmail(e.target.value)} />
        <Input label="Password" type="password" value={password} onChange={e=>setPassword(e.target.value)} />
        {err && <div className="text-rose-600 text-sm">{err}</div>}
        <Button type="submit" className="w-full">Sign in</Button>
        <div className="text-sm text-slate-500">No account? <Link to="/register" className="text-emerald-700">Register</Link></div>
      </form>
    </div>
  );
}
