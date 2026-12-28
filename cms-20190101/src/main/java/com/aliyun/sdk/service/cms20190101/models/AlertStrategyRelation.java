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
 * {@link AlertStrategyRelation} extends {@link TeaModel}
 *
 * <p>AlertStrategyRelation</p>
 */
public class AlertStrategyRelation extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AlertName")
    private String alertName;

    @com.aliyun.core.annotation.NameInMap("StrategyUuid")
    private String strategyUuid;

    private AlertStrategyRelation(Builder builder) {
        this.alertName = builder.alertName;
        this.strategyUuid = builder.strategyUuid;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AlertStrategyRelation create() {
        return builder().build();
    }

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

    public static final class Builder {
        private String alertName; 
        private String strategyUuid; 

        private Builder() {
        } 

        private Builder(AlertStrategyRelation model) {
            this.alertName = model.alertName;
            this.strategyUuid = model.strategyUuid;
        } 

        /**
         * <p>The name of the alert rule.</p>
         * 
         * <strong>example:</strong>
         * <p>ecs-demo-cpu-001</p>
         */
        public Builder alertName(String alertName) {
            this.alertName = alertName;
            return this;
        }

        /**
         * <p>The UUID of the notification policy.</p>
         * 
         * <strong>example:</strong>
         * <p>a85cf0de7b5042cf91e368c97b026be4</p>
         */
        public Builder strategyUuid(String strategyUuid) {
            this.strategyUuid = strategyUuid;
            return this;
        }

        public AlertStrategyRelation build() {
            return new AlertStrategyRelation(this);
        } 

    } 

}
