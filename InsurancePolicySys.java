abstract class InsurancePolicy {
    private int age;
    private double coverage;

    public InsurancePolicy(int age, double coverage) throws Exception {
        if (age <= 0 || coverage <= 0) throw new Exception("Invalid details!");
        this.age = age;
        this.coverage = coverage;
    }

    public int getAge() { return age; }
    public double getCoverage() { return coverage; }

    public abstract double calculatePremium();
}

class HealthInsurance extends InsurancePolicy {
    public HealthInsurance(int age, double coverage) throws Exception { super(age, coverage); }

    @Override
    public double calculatePremium() { return getCoverage() * 0.05 + getAge() * 2; }
}

class LifeInsurance extends InsurancePolicy {
    public LifeInsurance(int age, double coverage) throws Exception { super(age, coverage); }

    @Override
    public double calculatePremium() { return getCoverage() * 0.1 + getAge(); }
}

class TravelInsurance extends InsurancePolicy {
    public TravelInsurance(int age, double coverage) throws Exception { super(age, coverage); }

    @Override
    public double calculatePremium() { return getCoverage() * 0.03 + getAge() * 1.5; }
}

