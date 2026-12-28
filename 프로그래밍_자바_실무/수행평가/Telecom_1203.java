package Telecom_1203;

class Plan {
    private String name;    // 요금제명
    private int basicFee;   // 기본요금

    public Plan(String name, int basicFee) {
        this.name = name;
        this.basicFee = basicFee;
    }

    public int getFee() {
        return basicFee;
    }

    public void printInfo() {
        System.out.println("요금제 : " + name);
        System.out.println("기본요금 : " + basicFee + "원");
    }
}

class DataPlan extends Plan {
    private int extraData;      // 추가 데이터(GB)
    private int discountRate;   // 할인율(%)

    public DataPlan(String name, int basicFee, int extraData, int discountRate) {
        super(name, basicFee);  // 부모 생성자로 초기화
        this.extraData = extraData;
        this.discountRate = discountRate;
    }

    @Override
    public int getFee() {
        int total = super.getFee() + extraData * 1000;  // 기본요금 + 추가 데이터 요금
        int discount = total * discountRate / 100;      // 할인 금액
        return total - discount;
    }

    @Override
    public void printInfo() {
        System.out.println("<<DATA PLAN>>");
        super.printInfo();  // 요금제명, 기본요금 출력
        System.out.println("추가 데이터 : " + extraData + "GB");
        System.out.println("할인율 : " + discountRate + "%");
        System.out.println("월 납부액 : " + getFee() + "원");
    }
}

public class Main {
    public static void main(String[] args) {
        DataPlan p1 = new DataPlan("5G 라이트", 35000, 3, 10);
        DataPlan p2 = new DataPlan("LTE 스탠다드", 29000, 5, 5);
        DataPlan p3 = new DataPlan("5G 프리미엄", 55000, 10, 20);

        p1.printInfo();
        System.out.println();
        p2.printInfo();
        System.out.println();
        p3.printInfo();
    }
}
