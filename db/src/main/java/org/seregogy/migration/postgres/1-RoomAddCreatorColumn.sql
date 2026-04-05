ALTER TABLE rooms
ADD creator_id UUID REFERENCES users(id);