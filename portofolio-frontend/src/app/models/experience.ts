export type ExperienceType = 'WORK' | 'VOLUNTEERING' | 'EDUCATION';

export interface Experience {
  id: number;
  type: ExperienceType;
  organization: string;
  role: string;
  location: string;
  period: string;
  startDate: string;
  summary: string;
  technologies: string[];
  highlights: string[];
}