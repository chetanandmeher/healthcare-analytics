import { useEffect, useState } from 'react';
import { Card, CardContent, CardHeader, CardTitle } from '@/components/ui/card';
import { Button } from '@/components/ui/button';
import { Input } from '@/components/ui/input';
import { Search, Edit, Trash2, Phone, Mail } from 'lucide-react';
import axiosInstance from '@/lib/axios';
import { toast } from 'sonner';
import { useNavigate } from 'react-router-dom';

interface Patient {
  id: string;
  name: string;
  email: string;
  phone: string;
  age: number;
  lastVisit: string;
  condition?: string;
}

const Patients = () => {
  const [patients, setPatients] = useState<Patient[]>([]);
  const [loading, setLoading] = useState(true);
  const [searchQuery, setSearchQuery] = useState('');
  const navigate = useNavigate();

  useEffect(() => {
    fetchPatients();
  }, []);

  const fetchPatients = async () => {
    try {
      const response = await axiosInstance.get('/doctor/patients');
      setPatients(response.data);
    } catch (error) {
      toast.error('Failed to load patients');
      // Mock data for demo
      setPatients([
        {
          id: '1',
          name: 'John Doe',
          email: 'john@example.com',
          phone: '+1 234 567 8900',
          age: 45,
          lastVisit: '2025-01-05',
          condition: 'Hypertension',
        },
        {
          id: '2',
          name: 'Jane Smith',
          email: 'jane@example.com',
          phone: '+1 234 567 8901',
          age: 32,
          lastVisit: '2025-01-08',
          condition: 'Diabetes',
        },
        {
          id: '3',
          name: 'Robert Johnson',
          email: 'robert@example.com',
          phone: '+1 234 567 8902',
          age: 58,
          lastVisit: '2025-01-10',
          condition: 'Arthritis',
        },
      ]);
    } finally {
      setLoading(false);
    }
  };

  const handleDelete = async (id: string) => {
    if (!confirm('Are you sure you want to remove this patient?')) return;

    try {
      await axiosInstance.delete(`/patients/${id}`);
      setPatients(patients.filter(p => p.id !== id));
      toast.success('Patient removed successfully');
    } catch (error) {
      toast.error('Failed to remove patient');
    }
  };

  const filteredPatients = patients.filter(patient =>
    patient.name.toLowerCase().includes(searchQuery.toLowerCase()) ||
    patient.email.toLowerCase().includes(searchQuery.toLowerCase())
  );

  if (loading) {
    return (
      <div className="flex items-center justify-center h-64">
        <div className="h-12 w-12 animate-spin rounded-full border-4 border-primary border-t-transparent"></div>
      </div>
    );
  }

  return (
    <div className="space-y-6">
      <div className="flex items-center justify-between">
        <div>
          <h1 className="text-3xl font-bold">My Patients</h1>
          <p className="text-muted-foreground mt-1">Manage your patient records</p>
        </div>
        <Button onClick={() => navigate('/doctor/patient/add')}>
          Add New Patient
        </Button>
      </div>

      <Card>
        <CardHeader>
          <div className="relative">
            <Search className="absolute left-3 top-1/2 -translate-y-1/2 h-5 w-5 text-muted-foreground" />
            <Input
              placeholder="Search patients by name or email..."
              value={searchQuery}
              onChange={(e) => setSearchQuery(e.target.value)}
              className="pl-10"
            />
          </div>
        </CardHeader>
        <CardContent>
          <div className="space-y-4">
            {filteredPatients.map((patient) => (
              <div
                key={patient.id}
                className="p-4 border border-border rounded-lg hover:shadow-md transition-all"
              >
                <div className="flex items-start justify-between">
                  <div className="flex-1">
                    <h3 className="text-lg font-semibold">{patient.name}</h3>
                    <div className="mt-2 space-y-1">
                      <div className="flex items-center gap-2 text-sm text-muted-foreground">
                        <Mail className="h-4 w-4" />
                        {patient.email}
                      </div>
                      <div className="flex items-center gap-2 text-sm text-muted-foreground">
                        <Phone className="h-4 w-4" />
                        {patient.phone}
                      </div>
                    </div>
                    <div className="mt-3 flex gap-4 text-sm">
                      <span className="px-3 py-1 bg-accent rounded-full">Age: {patient.age}</span>
                      {patient.condition && (
                        <span className="px-3 py-1 bg-warning/10 text-warning rounded-full">
                          {patient.condition}
                        </span>
                      )}
                      <span className="text-muted-foreground">
                        Last visit: {new Date(patient.lastVisit).toLocaleDateString()}
                      </span>
                    </div>
                  </div>
                  <div className="flex gap-2">
                    <Button variant="outline" size="icon">
                      <Edit className="h-4 w-4" />
                    </Button>
                    <Button
                      variant="outline"
                      size="icon"
                      onClick={() => handleDelete(patient.id)}
                    >
                      <Trash2 className="h-4 w-4 text-destructive" />
                    </Button>
                  </div>
                </div>
              </div>
            ))}
          </div>
        </CardContent>
      </Card>
    </div>
  );
};

export default Patients;
