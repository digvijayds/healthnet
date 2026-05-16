import { useEffect, useState } from 'react';
import Card from '../../components/ui/Card.jsx';
import Input from '../../components/ui/Input.jsx';
import Button from '../../components/ui/Button.jsx';
import { CitizenAPI } from '../../api/endpoints.js';

export default function CitizenProfile(){
  const [form,setForm]=useState({
    citizenId:null,
    nationalId:'',
    phone:'',
    address:'',
    dob:'',
    gender:'',
    contactInfo:'',
    bloodGroup:'',
    allergies:'',
    medicalHistory:'',
  });
  const [isEditing,setIsEditing]=useState(false);
  const [loading,setLoading]=useState(true);
  const [msg,setMsg]=useState('');
  const upd = (k)=>(e)=>setForm({...form,[k]:e.target.value});
  const submit = async (e)=>{ e.preventDefault();
    const payload = {
      nationalId: form.nationalId,
      phone: form.phone,
      address: form.address,
      dob: form.dob || undefined,
      gender: form.gender,
      contactInfo: form.contactInfo,
      healthProfile: {
        bloodGroup: form.bloodGroup,
        allergies: form.allergies,
        medicalHistory: form.medicalHistory,
      },
    };
    try {
      if (form.citizenId) await CitizenAPI.updateMe(payload);
      else await CitizenAPI.create(payload);
      setMsg('Profile saved successfully');
      setIsEditing(false);
      setTimeout(() => setMsg(''), 3000);
    } catch(err){ setMsg(err?.response?.data?.error||'Error'); }
  };

  useEffect(()=>{
    setLoading(true);
    CitizenAPI.me().then(res => {
      const data = res.data;
      if (data && data.id) {
        setForm({
          citizenId: data.id,
          nationalId: data.nationalId || '',
          phone: data.phone || '',
          address: data.address || '',
          dob: data.dob || '',
          gender: data.gender || '',
          contactInfo: data.contactInfo || '',
          bloodGroup: data.healthProfile?.bloodGroup || '',
          allergies: data.healthProfile?.allergies || '',
          medicalHistory: data.healthProfile?.medicalHistory || '',
        });
        setIsEditing(false);
      } else {
        setIsEditing(true);
      }
      setLoading(false);
    }).catch(err => {
      console.error('Failed to load citizen profile:', err);
      setMsg('Could not load profile. Please try again.');
      setIsEditing(true);
      setLoading(false);
    });
  }, []);
  return (
    <Card title="Health Profile">
      {loading ? (
        <div className="text-center py-8"><p className="text-slate-600">Loading profile...</p></div>
      ) : form.citizenId && !isEditing ? (
        <div className="bg-white p-8 rounded-xl shadow w-full max-w-2xl space-y-4">
          <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
            <div className="rounded-2xl border p-4 bg-slate-50">
              <p className="text-xs uppercase tracking-wide text-slate-500">Citizen ID</p>
              <p className="mt-2 font-semibold text-slate-900">{form.citizenId}</p>
            </div>
            <div className="rounded-2xl border p-4 bg-slate-50">
              <p className="text-xs uppercase tracking-wide text-slate-500">Status</p>
                <p className="mt-2 font-semibold text-slate-900">{form.citizenId ? 'Profile saved' : 'Pending'}</p>
            </div>
          </div>
          <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
            <div className="rounded-2xl border p-4">
              <p className="text-xs uppercase tracking-wide text-slate-500">National ID</p>
              <p className="mt-2 text-slate-900">{form.nationalId}</p>
            </div>
            <div className="rounded-2xl border p-4">
              <p className="text-xs uppercase tracking-wide text-slate-500">Phone</p>
              <p className="mt-2 text-slate-900">{form.phone}</p>
            </div>
          </div>
          <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
            <div className="rounded-2xl border p-4">
              <p className="text-xs uppercase tracking-wide text-slate-500">Address</p>
              <p className="mt-2 text-slate-900">{form.address}</p>
            </div>
            <div className="rounded-2xl border p-4">
              <p className="text-xs uppercase tracking-wide text-slate-500">Contact Info</p>
              <p className="mt-2 text-slate-900">{form.contactInfo}</p>
            </div>
          </div>
          <div className="grid grid-cols-1 md:grid-cols-3 gap-4">
            <div className="rounded-2xl border p-4">
              <p className="text-xs uppercase tracking-wide text-slate-500">DOB</p>
              <p className="mt-2 text-slate-900">{form.dob}</p>
            </div>
            <div className="rounded-2xl border p-4">
              <p className="text-xs uppercase tracking-wide text-slate-500">Gender</p>
              <p className="mt-2 text-slate-900">{form.gender}</p>
            </div>
            <div className="rounded-2xl border p-4">
              <p className="text-xs uppercase tracking-wide text-slate-500">Blood Group</p>
              <p className="mt-2 text-slate-900">{form.bloodGroup}</p>
            </div>
          </div>
          <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
            <div className="rounded-2xl border p-4">
              <p className="text-xs uppercase tracking-wide text-slate-500">Allergies</p>
              <p className="mt-2 text-slate-900">{form.allergies || 'None reported'}</p>
            </div>
            <div className="rounded-2xl border p-4">
              <p className="text-xs uppercase tracking-wide text-slate-500">Medical History</p>
              <p className="mt-2 text-slate-900 whitespace-pre-wrap">{form.medicalHistory || 'No history added yet.'}</p>
            </div>
          </div>
          <div className="flex items-center gap-4">
            <Button onClick={()=>setIsEditing(true)}>Edit Profile</Button>
            {msg && <span className="text-emerald-700">{msg}</span>}
          </div>
        </div>
      ) : (
      <form onSubmit={submit} className="bg-white p-8 rounded-xl shadow w-full max-w-2xl space-y-4">
        <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
          <Input label="National ID" value={form.nationalId} onChange={upd('nationalId')}/>
          <Input label="Phone" type="tel" value={form.phone} onChange={upd('phone')}/>
        </div>
        <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
          <Input label="Address" value={form.address} onChange={upd('address')}/>
          <Input label="Contact Info" value={form.contactInfo} onChange={upd('contactInfo')}/>
        </div>
        <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
          <Input label="Date of Birth" type="date" value={form.dob} onChange={upd('dob')}/>
          <label className="block">
            <span className="text-sm text-slate-600">Gender</span>
            <select value={form.gender} onChange={upd('gender')} className="mt-1 w-full border rounded px-3 py-2">
              <option value="">Select</option>
              <option value="Male">Male</option>
              <option value="Female">Female</option>
              <option value="Other">Other</option>
            </select>
          </label>
        </div>
        <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
          <Input label="Blood Group" value={form.bloodGroup} onChange={upd('bloodGroup')}/>
          <Input label="Allergies" value={form.allergies} onChange={upd('allergies')}/>
        </div>
        <label className="block">
          <span className="text-sm text-slate-600">Medical History</span>
          <textarea
            value={form.medicalHistory}
            onChange={upd('medicalHistory')}
            className="mt-1 w-full border rounded px-3 py-2 min-h-[120px]"
            placeholder="Describe past diagnoses, chronic conditions, medications..."
          />
        </label>
        <div className="flex flex-wrap items-center gap-4">
          <Button type="submit">Save Profile</Button>
          {msg && <span className="text-emerald-700">{msg}</span>}
        </div>
      </form>
      )}
    </Card>
  );
}
