class SeriesWithRecurstion
{
	static void Series(int num)
	{
		if (num==11)
			return;
		System.out.println(num);
		Series(num+1);
	}
	public static void main(String [] arg)
	{
		Series(1);
	}
}
