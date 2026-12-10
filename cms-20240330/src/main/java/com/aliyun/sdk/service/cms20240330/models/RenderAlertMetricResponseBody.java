// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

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
 * {@link RenderAlertMetricResponseBody} extends {@link TeaModel}
 *
 * <p>RenderAlertMetricResponseBody</p>
 */
public class RenderAlertMetricResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("alertMetricId")
    private String alertMetricId;

    @com.aliyun.core.annotation.NameInMap("expr")
    private String expr;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private RenderAlertMetricResponseBody(Builder builder) {
        this.alertMetricId = builder.alertMetricId;
        this.expr = builder.expr;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static RenderAlertMetricResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return alertMetricId
     */
    public String getAlertMetricId() {
        return this.alertMetricId;
    }

    /**
     * @return expr
     */
    public String getExpr() {
        return this.expr;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private String alertMetricId; 
        private String expr; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(RenderAlertMetricResponseBody model) {
            this.alertMetricId = model.alertMetricId;
            this.expr = model.expr;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The input metric ID used to confirm the request source.</p>
         * 
         * <strong>example:</strong>
         * <p>metric-group-123</p>
         */
        public Builder alertMetricId(String alertMetricId) {
            this.alertMetricId = alertMetricId;
            return this;
        }

        /**
         * <p>The rendered complete query expression that can be directly executed.</p>
         * 
         * <strong>example:</strong>
         * <p>avg(container_cpu_usage_seconds_total{instance=&quot;i-abc123&quot;, region=&quot;cn-hangzhou&quot;}) by (pod)</p>
         */
        public Builder expr(String expr) {
            this.expr = expr;
            return this;
        }

        /**
         * <p>The unique ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>0CEC5375-C554-562B-A65F-*****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public RenderAlertMetricResponseBody build() {
            return new RenderAlertMetricResponseBody(this);
        } 

    } 

}
