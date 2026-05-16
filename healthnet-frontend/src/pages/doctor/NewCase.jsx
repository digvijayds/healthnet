import { useState } from 'react';
import Card from '../../components/ui/Card.jsx';
import Input from '../../components/ui/Input.jsx';
import Button from '../../components/ui/Button.jsx';
import { CaseAPI } from '../../api/endpoints.js';
import { CitizenAPI } from '../../api/endpoints.js';
import useFetch from '../../hooks/useFetch.js';

export default function NewCase(){
  const [f,setF]=useState({ citizenId:'', disease:'', diagnosis:'', diagnosisDate:'', diseaseType:'', status:'OPEN', notes:'' });
  const [msg,setMsg]=useState('');
  const [error,setError]=useState('');
  const u=(k)=>(e)=>setF({...f,[k]:e.target.value});
  const { data: citizens, loading: citizensLoading } = useFetch(()=>CitizenAPI.list(0), []);
  const submit=async(e)=>{ e.preventDefault();
    try{ 
      const caseData = {
        ...f, 
        citizenId: Number(f.citizenId),
        diagnosisDate: f.diagnosisDate ? new Date(f.diagnosisDate).toISOString().split('T')[0] : null
      };
      await CaseAPI.create(caseData); 
      setMsg('Case created successfully!'); 
      setError('');
      setF({ citizenId:'', disease:'', diagnosis:'', diagnosisDate:'', diseaseType:'', status:'OPEN', notes:'' });
    }
    catch(err){ 
      console.error('Case creation error:', err);
      setError(err?.response?.data?.message || err?.response?.data?.error || 'Failed to create case'); 
      setMsg('');
    }
  };
  return (
    <Card title="New Case">
      <form onSubmit={submit} className="space-y-4 max-w-2xl">
        <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
          <label className="block">
            <span className="text-sm text-slate-600">Select Citizen</span>
            <select value={f.citizenId} onChange={u('citizenId')} className="mt-1 w-full border rounded px-3 py-2">
              <option value="">Choose a citizen</option>
              {citizens?.content?.map(c => (
                <option key={c.id} value={c.id}>{c.fullName || `Citizen ${c.id}`} — ID {c.id}</option>
              ))}
            </select>
            {citizensLoading && <p className="text-xs text-slate-500 mt-1">Loading citizens…</p>}
          </label>
          <Input label="Disease" value={f.disease} onChange={u('disease')} required/>
        </div>
        <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
          <Input label="Disease Type" value={f.diseaseType} onChange={u('diseaseType')} placeholder="e.g., Viral, Bacterial, Chronic"/>
          <Input label="Diagnosis Date" type="date" value={f.diagnosisDate} onChange={u('diagnosisDate')} required/>
          <label className="block">
            <span className="text-sm text-slate-600">Treatment Status</span>
            <select value={f.status} onChange={u('status')} className="mt-1 w-full border rounded px-3 py-2">
              {['OPEN','UNDER_TREATMENT','RECOVERED','CLOSED'].map(s=><option key={s} value={s}>{s.replace('_',' ')}</option>)}
            </select>
          </label>
        </div>
        <label className="block">
          <span className="text-sm text-slate-600">Symptoms / Notes</span>
          <textarea value={f.diagnosis} onChange={u('diagnosis')} className="mt-1 w-full border rounded px-3 py-2 min-h-[120px]" placeholder="Describe symptoms and any clinical notes" />
        </label>
        <label className="block">
          <span className="text-sm text-slate-600">Additional Notes</span>
          <textarea value={f.notes} onChange={u('notes')} className="mt-1 w-full border rounded px-3 py-2 min-h-[92px]" placeholder="Add treatment plan, follow-up notes, or referral comments" />
        </label>
        <div className="flex items-center gap-4">
          <Button type="submit" disabled={!f.citizenId || !f.disease}>Create Case</Button>
          {msg && <span className="text-emerald-700">{msg}</span>}
          {error && <span className="text-rose-600">{error}</span>}
        </div>
      </form>
    </Card>
  );
}
