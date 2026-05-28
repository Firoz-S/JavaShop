class A{
	public A(){
		System.out.println("in A()");
	}
	public A(int n){
		this();
		System.out.println("in int A()");
	}
}
class B extends A{
	public B(){
		this(5);
		System.out.println("in B()");
	}
	public B(int n){
		super(n);
		System.out.println("in int B()");
	}
}

class Demo{
	public static void main(String [] args){
		B obj=new B();
	}
}