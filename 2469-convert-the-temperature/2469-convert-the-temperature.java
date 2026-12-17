class Solution {
    public double[] convertTemperature(double c) {
        double k=c + 273.15;
        double f=c * 1.80 + 32.00;
        double ans[] = {k,f};
        return ans;

    }
}