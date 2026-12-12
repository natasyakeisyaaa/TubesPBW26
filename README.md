# TubesPBW26

## Instruksi Setup
1. Copy .env.example dengan command cp .env.example .env untuk mendapatkan file .env
2. Ubah isi file .env dan isi semua atributnya
3. Copy DDL yang ada di dalam db/schema.sql ke dalam database
4. Build project dengan ./gradlew build
5. Jalankan project dengan ./gradlew bootRun (admin seeding di run pertama)
6. Buka localhost:/6767 dan isi username dan password yang ditentukan di env