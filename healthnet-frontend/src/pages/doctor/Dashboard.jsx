import React from 'react';
import { Users, FileText, ClipboardList, Activity, MapPin } from 'lucide-react';
import { Stat } from '../../components/ui/Stat';
import { Card, CardHeader, CardTitle, CardContent } from '../../components/ui/Card';
import { Table, TableBody, TableCell, TableHead, TableHeader, TableRow } from '../../components/ui/Table';
import { Badge } from '../../components/ui/Badge';
import Button from '../../components/ui/Button';

const MOCK_CASES = [
  { id: 'CAS-2026-892', patient: 'Rahul Sharma', disease: 'Dengue Fever', date: '2026-05-14', status: 'OPEN' },
  { id: 'CAS-2026-890', patient: 'Anita Patel', disease: 'Tuberculosis', date: '2026-05-12', status: 'UNDER_TREATMENT' },
  { id: 'CAS-2026-885', patient: 'Vikram Singh', disease: 'Malaria', date: '2026-05-10', status: 'RECOVERED' },
  { id: 'CAS-2026-881', patient: 'Priya Kumar', disease: 'Cholera', date: '2026-05-08', status: 'UNDER_TREATMENT' },
];

export default function Dashboard() {
  return (
    <div className="space-y-6">
      <div className="flex items-center justify-between">
        <div>
          <h1 className="text-2xl font-bold tracking-tight text-surface-900">Doctor Dashboard</h1>
          <p className="text-surface-500">Manage your patients, report cases, and monitor local outbreaks.</p>
        </div>
        <Button className="gap-2">
          <ClipboardList className="w-4 h-4" />
          Report New Case
        </Button>
      </div>

      <div className="grid gap-6 sm:grid-cols-2 lg:grid-cols-4">
        <Stat
          title="My Active Cases"
          value="24"
          icon={Users}
          trend="up"
          trendValue="3"
        />
        <Stat
          title="Pending Updates"
          value="7"
          icon={FileText}
          trend="down"
          trendValue="2"
        />
        <Stat
          title="Recovered (This Month)"
          value="18"
          icon={Activity}
          trend="up"
          trendValue="12%"
        />
        <Stat
          title="Local Outbreaks"
          value="1"
          icon={MapPin}
        />
      </div>

      <div className="grid gap-6 lg:grid-cols-3">
        <Card className="lg:col-span-2">
          <CardHeader className="flex flex-row items-center justify-between pb-2">
            <CardTitle>Recent Cases</CardTitle>
            <Button variant="ghost" size="sm">View All</Button>
          </CardHeader>
          <CardContent>
            <Table>
              <TableHeader>
                <TableRow>
                  <TableHead>Case ID</TableHead>
                  <TableHead>Patient</TableHead>
                  <TableHead>Disease</TableHead>
                  <TableHead>Date</TableHead>
                  <TableHead>Status</TableHead>
                </TableRow>
              </TableHeader>
              <TableBody>
                {MOCK_CASES.map(c => (
                  <TableRow key={c.id}>
                    <TableCell className="font-medium text-brand-600">{c.id}</TableCell>
                    <TableCell>{c.patient}</TableCell>
                    <TableCell>{c.disease}</TableCell>
                    <TableCell className="text-surface-500">{c.date}</TableCell>
                    <TableCell>
                      <Badge variant={
                        c.status === 'OPEN' ? 'danger' :
                          c.status === 'UNDER_TREATMENT' ? 'warning' : 'success'
                      }>
                        {c.status.replace('_', ' ')}
                      </Badge>
                    </TableCell>
                  </TableRow>
                ))}
              </TableBody>
            </Table>
          </CardContent>
        </Card>

        <div className="space-y-6">
          <Card className="bg-brand-50 border-brand-200">
            <CardHeader>
              <CardTitle className="text-brand-800 flex items-center gap-2">
                <Activity className="w-5 h-5" />
                Local Alert
              </CardTitle>
            </CardHeader>
            <CardContent>
              <p className="text-sm text-brand-700 font-medium mb-3">
                Dengue Fever outbreak suspected in your reporting district.
              </p>
              <p className="text-xs text-brand-600/80 mb-4">
                Please ensure all suspected cases are logged within 24 hours. The Epidemiologist team is monitoring the situation.
              </p>
              <Button variant="primary" className="w-full text-xs h-9">View Protocol</Button>
            </CardContent>
          </Card>
        </div>
      </div>
    </div>
  );
}
