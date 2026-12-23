// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.agentloop20260520.models;

import com.aliyun.sdk.gateway.pop.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.pop.models.*;

/**
 * 
 * {@link GetLoopieAgentRequest} extends {@link RequestModel}
 *
 * <p>GetLoopieAgentRequest</p>
 */
public class GetLoopieAgentRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("name")
    @com.aliyun.core.annotation.Validation(required = true)
    private String name;

    private GetLoopieAgentRequest(Builder builder) {
        super(builder);
        this.name = builder.name;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetLoopieAgentRequest create() {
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

    public static final class Builder extends Request.Builder<GetLoopieAgentRequest, Builder> {
        private String name; 

        private Builder() {
            super();
        } 

        private Builder(GetLoopieAgentRequest request) {
            super(request);
            this.name = request.name;
        } 

        /**
         * <p>The business name of the Loopie assistant to query. Currently, this parameter is fixed to agentloop_bot.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>agentloop_bot</p>
         */
        public Builder name(String name) {
            this.putPathParameter("name", name);
            this.name = name;
            return this;
        }

        @Override
        public GetLoopieAgentRequest build() {
            return new GetLoopieAgentRequest(this);
        } 

    } 

}
