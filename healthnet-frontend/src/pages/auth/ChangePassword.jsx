import { useState } from 'react';
import Card from '../../components/ui/Card.jsx';
import Input from '../../components/ui/Input.jsx';
import Button from '../../components/ui/Button.jsx';
import { AuthAPI } from '../../api/endpoints.js';

export default function ChangePassword(){
  const [form, setForm] = useState({ currentPassword:'', newPassword:'', confirmPassword:'' });
  const [message, setMessage] = useState('');
  const [error, setError] = useState('');

  const update = (key) => (e) => setForm({...form,[key]:e.target.value});
  const submit = async (e) => {
    e.preventDefault();
    setMessage('');
    setError('');

    if (form.newPassword !== form.confirmPassword) {
      setError('New password and confirmation must match.');
      return;
    }
    if (form.newPassword.length < 6) {
      setError('New password must be at least 6 characters.');
      return;
    }

    try {
      await AuthAPI.changePassword({
        currentPassword: form.currentPassword,
        newPassword: form.newPassword,
      });
      setMessage('Password changed successfully.');
      setForm({ currentPassword:'', newPassword:'', confirmPassword:'' });
    } catch (err) {
      console.error('Change password failed', err);
      setError(err?.response?.data?.message || err?.response?.data?.error || 'Unable to change password.');
    }
  };

  return (
    <Card title="Change Password">
      <form onSubmit={submit} className="space-y-4 max-w-xl">
        <Input
          label="Current Password"
          type="password"
          value={form.currentPassword}
          onChange={update('currentPassword')}
          required
        />
        <Input
          label="New Password"
          type="password"
          value={form.newPassword}
          onChange={update('newPassword')}
          required
        />
        <Input
          label="Confirm New Password"
          type="password"
          value={form.confirmPassword}
          onChange={update('confirmPassword')}
          required
        />
        <div className="flex items-center gap-4">
          <Button type="submit" className="bg-brand-600">Update Password</Button>
          {message && <span className="text-emerald-700">{message}</span>}
          {error && <span className="text-rose-600">{error}</span>}
        </div>
      </form>
    </Card>
  );
}
