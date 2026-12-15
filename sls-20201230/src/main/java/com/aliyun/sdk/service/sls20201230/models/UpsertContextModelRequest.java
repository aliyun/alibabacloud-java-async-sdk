// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sls20201230.models;

import com.aliyun.sdk.gateway.sls.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.sls.models.*;

/**
 * 
 * {@link UpsertContextModelRequest} extends {@link RequestModel}
 *
 * <p>UpsertContextModelRequest</p>
 */
public class UpsertContextModelRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("name")
    private String name;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("elements")
    private java.util.List<java.util.Map<String, ?>> elements;

    private UpsertContextModelRequest(Builder builder) {
        super(builder);
        this.name = builder.name;
        this.elements = builder.elements;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpsertContextModelRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return elements
     */
    public java.util.List<java.util.Map<String, ?>> getElements() {
        return this.elements;
    }

    public static final class Builder extends Request.Builder<UpsertContextModelRequest, Builder> {
        private String name; 
        private java.util.List<java.util.Map<String, ?>> elements; 

        private Builder() {
            super();
        } 

        private Builder(UpsertContextModelRequest request) {
            super(request);
            this.name = request.name;
            this.elements = request.elements;
        } 

        /**
         * <p>The identity of the context model to which elements are written. This value is obtained from the request path /context-models/{name}/upsert and must be the name of an existing model created under the current account. Only uppercase and lowercase letters, digits, underscores (_), and hyphens (-) are supported. If the model does not exist, a 404 error is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>orders</p>
         */
        public Builder name(String name) {
            this.putPathParameter("name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The list of elements to be created or updated. Elements with the exact same type, domain, and name are replaced entirely rather than merged field by field. This operation only writes elements and does not delete any existing elements.</p>
         * 
         * <strong>example:</strong>
         * <p>[{
         *     &quot;kind&quot;: &quot;log_set&quot;,
         *     &quot;metadata&quot;: {
         *         &quot;name&quot;: &quot;orders_log&quot;,
         *         &quot;domain&quot;: &quot;sls&quot;
         *     },
         *     &quot;spec&quot;: {
         *         &quot;fields&quot;: [{
         *             &quot;name&quot;: &quot;order_id&quot;,
         *             &quot;type&quot;: &quot;string&quot;
         *         }, {
         *             &quot;name&quot;: &quot;amount&quot;,
         *             &quot;type&quot;: &quot;double&quot;
         *         }]
         *     }
         * }]</p>
         */
        public Builder elements(java.util.List<java.util.Map<String, ?>> elements) {
            this.putBodyParameter("elements", elements);
            this.elements = elements;
            return this;
        }

        @Override
        public UpsertContextModelRequest build() {
            return new UpsertContextModelRequest(this);
        } 

    } 

}
