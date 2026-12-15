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
 * {@link GetContextModelRequest} extends {@link RequestModel}
 *
 * <p>GetContextModelRequest</p>
 */
public class GetContextModelRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("name")
    private String name;

    private GetContextModelRequest(Builder builder) {
        super(builder);
        this.name = builder.name;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetContextModelRequest create() {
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

    public static final class Builder extends Request.Builder<GetContextModelRequest, Builder> {
        private String name; 

        private Builder() {
            super();
        } 

        private Builder(GetContextModelRequest request) {
            super(request);
            this.name = request.name;
        } 

        /**
         * <p>The identifier of the context model. This value is obtained from the request path /context-models/{name} and must be the name of an existing model under the current account. Only uppercase and lowercase letters, digits, underscores (_), and hyphens (-) are supported.</p>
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
        public GetContextModelRequest build() {
            return new GetContextModelRequest(this);
        } 

    } 

}
