package minggu5;


public class NilaiMahasiswa {

    // Divide and Conquer mencari nilai UTS tertinggi
    public static int maxUTS(Mahasiswa[] mhs, int l, int r){
        if(l == r){
            return mhs[l].uts;
        }

        int mid = (l + r) / 2;

        int leftMax = maxUTS(mhs, l, mid);
        int rightMax = maxUTS(mhs, mid + 1, r);

        return Math.max(leftMax, rightMax);
    }

    // Divide and Conquer mencari nilai UTS terendah
    static int minUTS(Mahasiswa[] mhs, int l, int r){
        if(l == r){
            return mhs[l].uts;
        }

        int mid = (l + r) / 2;

        int leftMin = minUTS(mhs, l, mid);
        int rightMin = minUTS(mhs, mid + 1, r);

        return Math.min(leftMin, rightMin);
    }

    // Brute Force menghitung rata-rata UAS
    static double rataUAS(Mahasiswa[] mhs){
        int total = 0;

        for(int i = 0; i < mhs.length; i++){
            total += mhs[i].uas;
        }

        return (double) total / mhs.length;
    }

    public static void main(String[] args) {

        Mahasiswa[] mhs = {
            new Mahasiswa("Ahmad","220101001",2022,78,82),
            new Mahasiswa("Budi","220101002",2022,85,88),
            new Mahasiswa("Cindy","220101003",2021,90,87),
            new Mahasiswa("Dian","220101004",2021,76,79),
            new Mahasiswa("Eko","220101005",2023,92,95),
            new Mahasiswa("Fajar","220101006",2020,88,85),
            new Mahasiswa("Gina","220101007",2023,80,83),
            new Mahasiswa("Hadi","220101008",2020,82,84)
        };

        int maxUTS = maxUTS(mhs, 0, mhs.length - 1);
        int minUTS = minUTS(mhs, 0, mhs.length - 1);
        double rataUAS = rataUAS(mhs);

        System.out.println("Nilai UTS tertinggi : " + maxUTS);
        System.out.println("Nilai UTS terendah : " + minUTS);
        System.out.println("Rata-rata nilai UAS : " + rataUAS);
    }
}