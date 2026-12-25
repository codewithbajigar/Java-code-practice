  class Lable{
	public static  void main(String a[]){
		String[][] name={{"munnu" ,"manoranjan"},{"raushan","pankaj"},{"dharam","raju"}};
		
		for (String[] s:name){
			for(String l:s){
				System.out.println(l);
			}
		}
		System.out.println("----------------------------------");
		search:
		for(int i=0;i<name.length;i++){
			for(int j=0;j<name[i].length;j++){
				System.out.println("i="+i+" ,j="+j);
				System.out.println(name[i][j]);
				if(name[i][j]=="pankaj"){
					break search;
				}
			}
		}
	}
  }
