class String_Reverse{
	public static void main(String[]args){
		String a=new String("Siddhartha");
		String rev="";
		for(int i=0;i<a.length();i++){
		rev=a.charAt(i)+rev;
		}
		System.out.println(rev);
	}
}