package ku.cs.services;

public interface Datasource<T> { // T == "Generic Data type"
    T readData();
    void writeData(T data);
}
