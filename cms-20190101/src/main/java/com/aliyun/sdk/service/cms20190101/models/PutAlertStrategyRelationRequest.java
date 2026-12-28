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
 * {@link PutAlertStrategyRelationRequest} extends {@link RequestModel}
 *
 * <p>PutAlertStrategyRelationRequest</p>
 */
public class PutAlertStrategyRelationRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AlertName")
    private String alertName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StrategyUuid")
    private String strategyUuid;

    private PutAlertStrategyRelationRequest(Builder builder) {
        super(builder);
        this.alertName = builder.alertName;
        this.strategyUuid = builder.strategyUuid;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static PutAlertStrategyRelationRequest create() {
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

    /**
     * @return strategyUuid
     */
    public String getStrategyUuid() {
        return this.strategyUuid;
    }

    public static final class Builder extends Request.Builder<PutAlertStrategyRelationRequest, Builder> {
        private String alertName; 
        private String strategyUuid; 

        private Builder() {
            super();
        } 

        private Builder(PutAlertStrategyRelationRequest request) {
            super(request);
            this.alertName = request.alertName;
            this.strategyUuid = request.strategyUuid;
        } 

        /**
         * AlertName.
         */
        public Builder alertName(String alertName) {
            this.putQueryParameter("AlertName", alertName);
            this.alertName = alertName;
            return this;
        }

        /**
         * StrategyUuid.
         */
        public Builder strategyUuid(String strategyUuid) {
            this.putQueryParameter("StrategyUuid", strategyUuid);
            this.strategyUuid = strategyUuid;
            return this;
        }

        @Override
        public PutAlertStrategyRelationRequest build() {
            return new PutAlertStrategyRelationRequest(this);
        } 

    } 

}
