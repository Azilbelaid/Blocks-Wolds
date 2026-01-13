package modelling;
import java.util.Objects;
import java.util.*;

public class Variable {
    public String name ; 
    public Set<Object> domain ; 

    
    public Variable(String name , Set<Object> domain ) {
        this.name=name;
        this.domain=domain;
    }


    public String getName(){
        return this.name;
    } 


    public Set<Object>  getDomain(){
        return this.domain;
    }  
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Variable)) return false;
        Variable other = (Variable) obj;
        return Objects.equals(this.name, other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }


public String toString() {
    return this.name;
}

}


