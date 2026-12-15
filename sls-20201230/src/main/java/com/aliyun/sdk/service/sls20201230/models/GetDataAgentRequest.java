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
 * {@link GetDataAgentRequest} extends {@link RequestModel}
 *
 * <p>GetDataAgentRequest</p>
 */
public class GetDataAgentRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("name")
    @com.aliyun.core.annotation.Validation(required = true)
    private String name;

    private GetDataAgentRequest(Builder builder) {
        super(builder);
        this.name = builder.name;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetDataAgentRequest create() {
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

    public static final class Builder extends Request.Builder<GetDataAgentRequest, Builder> {
        private String name; 

        private Builder() {
            super();
        } 

        private Builder(GetDataAgentRequest request) {
            super(request);
            this.name = request.name;
        } 

        /**
         * <p>The name of the DataAgent. The DataAgent must exist in the current account. The name can only contain uppercase and lowercase letters, digits, underscores (_), and hyphens (-), and must be 4 to 128 characters in length.</p>
         * <p>This parameter is required.</p>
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
        public GetDataAgentRequest build() {
            return new GetDataAgentRequest(this);
        } 

    } 

}
