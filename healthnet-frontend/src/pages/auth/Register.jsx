import { useState } from 'react';
import { useNavigate, Link } from 'react-router-dom';
import { AuthAPI } from '../../api/endpoints.js';
import { useAuth } from '../../context/AuthContext.jsx';
import { homeFor } from '../../utils/roles.js';
import Input from '../../components/ui/Input.jsx';
import Button from '../../components/ui/Button.jsx';

export default function Register(){
  const [form,setForm]=useState({ email:'', password:'', fullName:'', role:'CITIZEN' });
  const [err,setErr]=useState('');
  const { login } = useAuth();
  const nav = useNavigate();
  const update = (k)=>(e)=>setForm({...form,[k]:e.target.value});
  const submit = async (e)=>{ e.preventDefault(); setErr('');
    try { const { data } = await AuthAPI.register(form); login(data); nav(homeFor(data.role)); }
    catch(e){ setErr(e?.response?.data?.error || 'Failed'); }
  };
  return (
    <div className="min-h-screen flex items-center justify-center">
      <form onSubmit={submit} className="bg-white p-8 rounded-xl shadow w-96 space-y-4">
        <h1 className="text-2xl font-bold text-emerald-700">Create Account</h1>
        <Input label="Full name" value={form.fullName} onChange={update('fullName')}/>
        <Input label="Email" type="email" value={form.email} onChange={update('email')}/>
        <Input label="Password" type="password" value={form.password} onChange={update('password')}/>
        <label className="block">
          <span className="text-sm text-slate-600">Role</span>
          <select value={form.role} onChange={update('role')} className="mt-1 w-full border rounded px-3 py-2">
            {['CITIZEN','DOCTOR','EPIDEMIOLOGIST','ADMIN','COMPLIANCE_OFFICER','AUDITOR'].map(r=>
              <option key={r}>{r}</option>)}
          </select>
        </label>
        {err && <div className="text-rose-600 text-sm">{err}</div>}
        <Button type="submit" className="w-full">Register</Button>
        <div className="text-sm text-slate-500"><Link to="/login" className="text-emerald-700">Back to login</Link></div>
      </form>
    </div>
  );
}
