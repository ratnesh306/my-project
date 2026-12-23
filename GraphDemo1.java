import java.io.*;
import java.util.*;

class Graph{
	int v;
	ArrayList<Integer>adj[];

	Graph(int v){
	this.v=v;
	adj=new ArrayList[v];
	for(int i=0;i<v;i++)
	adj[i]=new ArrayList<>();
}

void add(int start,int end){
	adj[start].add(end);
}

	void show(){
	for(int i=0;i<v;i++){
	System.out.println("NODE"+i);
	for(int j=0;j<adj[i].size();j++){
	System.out.println(i+"-"+adj[i].get(j));
	}
	}
}
} 

class GraphDemo1{
public static void main(String args[]){
	Console c=System.console();
	
	int v=Integer.parseInt(c.readLine("Enter the number of verices:"));
	Graph g=new Graph(v);
while(true){
	int op=Integer.parseInt(c.readLine("1 Add, 2 Show and 3 exit: "));
	if(op==1){
		int start=Integer.parseInt(c.readLine("Enter the start node: "));
		int end=Integer.parseInt(c.readLine("Enter the end Node: "));
		g.add(start,end);
	}else if(op==2){
		g.show();
	}else if(op==3){
		System.out.println("Bye");
		break;
	}else{
		System.out.println("Invalid option");
	}
	}
}
} 