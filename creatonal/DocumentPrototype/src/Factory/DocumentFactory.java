
package Factory;

import Prototype.Copyable;

public class DocumentFactory<T extends Copyable<T>> {

    private T prototype;

    public DocumentFactory(T prototype) {
        this.prototype = prototype;
    }

    public void setDocument(T prototype) {
        this.prototype = prototype;
    }

    public T cloneDocument() {
        return prototype.clone();
    }
}
