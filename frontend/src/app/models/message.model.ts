export type ChannelType = 'EMAIL' | 'SMS' | 'WHATSAPP' | 'TEAMS' | 'SLACK' | 'VOICE_TRANSCRIPT';
export type RiskLevel = 'SAFE' | 'REVIEW' | 'HIGH_RISK';
export type ReviewStatus = 'PENDING' | 'REVIEWED' | 'CLEARED' | 'ESCALATED';

export interface ReviewEntry {
  reviewedAt: string;
  status: ReviewStatus;
  notes: string;
}

export interface MessageRecord {
  id: string;
  channel: ChannelType;
  sender: string;
  recipient: string;
  timestamp: string;
  content: string;
  region: string;
  riskScore: number;
  riskLevel: RiskLevel;
  flaggedReasons: string[];
  reviewed: boolean;
  reviewStatus: ReviewStatus;
  reviewerNotes: string;
  reviewHistory: ReviewEntry[];
  createdAt: string;
}
