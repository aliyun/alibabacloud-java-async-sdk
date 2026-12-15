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
 * {@link DeleteContextModelRequest} extends {@link RequestModel}
 *
 * <p>DeleteContextModelRequest</p>
 */
public class DeleteContextModelRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("name")
    private String name;

    private DeleteContextModelRequest(Builder builder) {
        super(builder);
        this.name = builder.name;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteContextModelRequest create() {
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

    public static final class Builder extends Request.Builder<DeleteContextModelRequest, Builder> {
        private String name; 

        private Builder() {
            super();
        } 

        private Builder(DeleteContextModelRequest request) {
            super(request);
            this.name = request.name;
        } 

        /**
         * <p>The identifier of the context model to delete. This value is obtained from the request path /context-models/{name}. Only letters, digits, underscores (_), and hyphens (-) are supported. If the model does not exist, a 404 error is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>orders</p>
         */
        public Builder name(String name) {
            this.putPathParameter("name", name);
            this.name = name;
            return this;
        }

        @Override
        public DeleteContextModelRequest build() {
            return new DeleteContextModelRequest(this);
        } 

    } 

}
