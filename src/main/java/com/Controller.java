package com;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {
@GetMapping(value="/get")  //endpoint
public String  getName() {
	return "Hello World";
}
    //localhost:8080/get       //crtl+shift+s(save)
@GetMapping (value="/sub")
public int getnumber() {
	int a=11;
	int b=12;
	return a-b;
}

@GetMapping(value="getName/{name}")
public String getName(@PathVariable String name) {
	return "Hello"+name;
}
//localhost:8080/getName/pavi

@GetMapping(value="getNum/{a}/{b}")
public String getName(@PathVariable int a,@PathVariable int b) {
if(a>b) {
	return a+"is greater";
}
else {
	return b+"is smaller";
}
}
              //USING PRIME
@GetMapping(value="getprime/{a}")
public String getPrime(@PathVariable int a) {
	boolean isPrime=true;
	for(int i=2;i<a;i++) {
		if(a%i==0) {
			isPrime=false;
		}
	}
	if(isPrime==true) {
		return "is Prime";
	}
	else {
		return "is not Prime";
	}
}
@GetMapping(value="getrev/{a}")
public String getrev(@PathVariable String a) {
	String b=" ";
	for(int i=a.length()-1;i>=0;i--) {
    b=b+a.charAt(i);
	}
    return b;
}
             //============REQUESTPARAM==========================
@GetMapping(value="getAcess")
		public  String  getaccess(@RequestParam String username,@RequestParam String password) {
			if(username.equals("Onesoft") && password.equals("onesoft@9040"))
			{
				return "Access Accept";
			}
			else {
				return "Acess Denied";
			}
}
@GetMapping(value="getstarts")
public String getstart(@RequestParam String name) {
	char a=name.charAt(0);
	char c=name.charAt(name.length()-1);
     if(a==c) {
		 return "StartWith"+c+"endsWith"+c;
	 }
	 else {
		 return "StartWith"+c+"endsWith"+c ;
	 }
 }
//===========normal max===============
@GetMapping (value="/getObject")
/*public Mobile getObj(@ RequestBody Mobile a) {
List<Mobile>getObj(@RequestBody List<Mobile>a){
	return a;
}*/
//==================object max=============
/*public Integer getObj(@RequestBody List<Mobile>a) {
	return a.stream().map(x->x.getPrice()).max(Comparable::compareTo).get();
}*/
public Mobile getObj(@RequestBody List<Mobile>a) {
	return a.stream().max(Comparator.comparing(Mobile::getPrice)).get();
}
@GetMapping(value="/getMax")
public List<Mobile >getObj1(@RequestBody List<Mobile>a) {
	return a.stream().filter(x->x.getPrice()>25000).collect(Collectors.toList());
}
@GetMapping(value="getsum")
public int getsum(@RequestParam List<Integer> a1) {
	//ArrayList<Integer>a1=new ArrayList<>();
	int sum=0;
	for(int i=0;i<a1.size();i++) {
		sum=sum+a1.get(i);
	}
		return sum;
	}
//=================startwith========================================
@GetMapping(value="/getstart1")
public String getstart1(@RequestParam String name) {
	int b=name.length()-1;
	if(name.charAt(0)==(name.charAt(b))) {
	return "Startwith"+name.charAt(0)+"EndsWith"+name.charAt(b);	
	}
	else {
	return "StartWith"+name.charAt(0)+"EndsWith"+name.charAt(b);
 }
}
//================================count from object=======================================
@GetMapping(value="getcount")
public Long getcount(@RequestBody List<Mobile>a) {
return a.stream().map(x->x.getPrice()).count();
//==========================http://localhost:8080/getcount===========================
}
//==================brand length is ================================
@GetMapping(value="getbrand")
public List<Mobile>brand(@RequestBody List<Mobile>a){
	return a.stream().filter(x->x.getBrand().length()<4).collect(Collectors.toList());//OP====http://localhost:8080/getbrand========
}

@GetMapping(value="getmerge")
public List<Integer> getmerge(@RequestParam List<Integer>a1,@RequestParam List<Integer>a2) {
	List<List<Integer>>merge=Arrays.asList(a1,a2);
	return merge.stream().flatMap(y->y.stream()).collect(Collectors.toList());
	//OP============================http://localhost:8080/getmerge?a1=10,20,30&a2=10,20,30=====================================
}
@GetMapping(value="getmerge1/{a3}/{a4}")
public List<Integer> getmerge1(@PathVariable List<Integer>a3,@PathVariable List<Integer>a4) {
	List<List<Integer>>merge=Arrays.asList(a3,a4);
	return merge.stream().flatMap(y->y.stream()).collect(Collectors.toList());
}//OP=======================http://localhost:8080/getmerge1/10,20,20/22,90,88=================================
@GetMapping(value="/gettotal")//=============using list to listprint==============
public List<Integer> gettot(@RequestParam List<Integer>a2 ) {
	return a2;
}
@GetMapping(value="/get/{a1}")
public List<Integer>getsorting(@PathVariable List<Integer>a1){
	return a1.stream().sorted().collect(Collectors.toList());
}
}
