// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20190101.models;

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
 * {@link DeleteAlertStrategyRelationRequest} extends {@link RequestModel}
 *
 * <p>DeleteAlertStrategyRelationRequest</p>
 */
public class DeleteAlertStrategyRelationRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AlertName")
    private String alertName;

    private DeleteAlertStrategyRelationRequest(Builder builder) {
        super(builder);
        this.alertName = builder.alertName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteAlertStrategyRelationRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return alertName
     */
    public String getAlertName() {
        return this.alertName;
    }

    public static final class Builder extends Request.Builder<DeleteAlertStrategyRelationRequest, Builder> {
        private String alertName; 

        private Builder() {
            super();
        } 

        private Builder(DeleteAlertStrategyRelationRequest request) {
            super(request);
            this.alertName = request.alertName;
        } 

        /**
         * <p>The name of the alert to be dissociated from the notification policy.</p>
         * 
         * <strong>example:</strong>
         * <p>ecs-demo-cpu-001</p>
         */
        public Builder alertName(String alertName) {
            this.putQueryParameter("AlertName", alertName);
            this.alertName = alertName;
            return this;
        }

        @Override
        public DeleteAlertStrategyRelationRequest build() {
            return new DeleteAlertStrategyRelationRequest(this);
        } 

    } 

}
