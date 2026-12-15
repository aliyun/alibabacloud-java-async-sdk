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
 * {@link DeleteDataAgentRequest} extends {@link RequestModel}
 *
 * <p>DeleteDataAgentRequest</p>
 */
public class DeleteDataAgentRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("name")
    private String name;

    private DeleteDataAgentRequest(Builder builder) {
        super(builder);
        this.name = builder.name;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteDataAgentRequest create() {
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

    public static final class Builder extends Request.Builder<DeleteDataAgentRequest, Builder> {
        private String name; 

        private Builder() {
            super();
        } 

        private Builder(DeleteDataAgentRequest request) {
            super(request);
            this.name = request.name;
        } 

        /**
         * <p>The name of the DataAgent to delete. This parameter is passed in the request path. If the DataAgent does not exist, a 404 error is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>order-analysis-agent</p>
         */
        public Builder name(String name) {
            this.putPathParameter("name", name);
            this.name = name;
            return this;
        }

        @Override
        public DeleteDataAgentRequest build() {
            return new DeleteDataAgentRequest(this);
        } 

    } 

}
