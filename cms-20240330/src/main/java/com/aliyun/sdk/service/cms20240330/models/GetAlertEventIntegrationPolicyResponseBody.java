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
 * {@link GetAlertEventIntegrationPolicyResponseBody} extends {@link TeaModel}
 *
 * <p>GetAlertEventIntegrationPolicyResponseBody</p>
 */
public class GetAlertEventIntegrationPolicyResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("alertEventIntegrationPolicy")
    private AlertEventIntegrationPolicyForView alertEventIntegrationPolicy;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private GetAlertEventIntegrationPolicyResponseBody(Builder builder) {
        this.alertEventIntegrationPolicy = builder.alertEventIntegrationPolicy;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetAlertEventIntegrationPolicyResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return alertEventIntegrationPolicy
     */
    public AlertEventIntegrationPolicyForView getAlertEventIntegrationPolicy() {
        return this.alertEventIntegrationPolicy;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private AlertEventIntegrationPolicyForView alertEventIntegrationPolicy; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetAlertEventIntegrationPolicyResponseBody model) {
            this.alertEventIntegrationPolicy = model.alertEventIntegrationPolicy;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The integration object.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *     &quot;alertEventIntegrationPolicyId&quot;: &quot;123123123123123123123&quot;,
         *     &quot;alertEventIntegrationPolicyName&quot;: &quot;My History&quot;,
         *     &quot;createTime&quot;: 1749451889000,
         *     &quot;defaultIntegrationRule&quot;: false,
         *     &quot;description&quot;: &quot;This is a note&quot;,
         *     &quot;enabled&quot;: true,
         *     &quot;token&quot;: &quot;10-123123123123&quot;,
         *     &quot;transformerSetting&quot;: [
         *       {
         *         &quot;source&quot;: &quot;data.subject&quot;,
         *         &quot;target&quot;: &quot;SUBJECT&quot;,
         *         &quot;type&quot;: &quot;SET_FIELD&quot;
         *       },
         *       {
         *         &quot;source&quot;: &quot;data.severity&quot;,
         *         &quot;target&quot;: &quot;SEVERITY&quot;,
         *         &quot;type&quot;: &quot;SET_FIELD&quot;
         *       },
         *       {
         *         &quot;source&quot;: &quot;data.startAlarmTime&quot;,
         *         &quot;target&quot;: &quot;TIME&quot;,
         *         &quot;type&quot;: &quot;SET_FIELD&quot;
         *       },
         *       {
         *         &quot;source&quot;: &quot;data.source&quot;,
         *         &quot;target&quot;: &quot;SOURCE&quot;,
         *         &quot;type&quot;: &quot;SET_FIELD&quot;
         *       },
         *       {
         *         &quot;source&quot;: &quot;data.status&quot;,
         *         &quot;target&quot;: &quot;STATUS&quot;,
         *         &quot;type&quot;: &quot;SET_FIELD&quot;
         *       },
         *       {
         *         &quot;labelKey&quot;: &quot;mylables&quot;,
         *         &quot;target&quot;: &quot;LABELS&quot;,
         *         &quot;type&quot;: &quot;SET_FIELD&quot;,
         *         &quot;value&quot;: &quot;mytest001&quot;
         *       },
         *       {
         *         &quot;labelKey&quot;: &quot;tags&quot;,
         *         &quot;source&quot;: &quot;data.resource.tags&quot;,
         *         &quot;target&quot;: &quot;RESOURCE_TAGS&quot;,
         *         &quot;type&quot;: &quot;SET_FIELD&quot;
         *       }
         *     ],
         *     &quot;type&quot;: &quot;ALERT_CUSTOM&quot;,
         *     &quot;updateTime&quot;: 1749611870000
         *   }</p>
         */
        public Builder alertEventIntegrationPolicy(AlertEventIntegrationPolicyForView alertEventIntegrationPolicy) {
            this.alertEventIntegrationPolicy = alertEventIntegrationPolicy;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>0B9377D9-C56B-5C2E-A8A4-A01D6CC3F4B8</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetAlertEventIntegrationPolicyResponseBody build() {
            return new GetAlertEventIntegrationPolicyResponseBody(this);
        } 

    } 

}
