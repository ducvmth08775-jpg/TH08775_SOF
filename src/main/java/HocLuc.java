public class HocLuc {
    public String xepLoai(double diem){
        if(diem<0||diem>10){
            throw new IllegalArgumentException("Diem phai nam trong khoang 0-10");
        }
        if(diem>=9.0){
            return "Xuất sắc";
        } else if (diem>=7){
            return "Giỏi";
        } else if (diem >= 5){
            return "Trung bình";
        } else{
            return "Yếu";
        }
    }
}