// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.hdr20170925.models;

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
 * {@link DescribeRecoveryPlanResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeRecoveryPlanResponseBody</p>
 */
public class DescribeRecoveryPlanResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Content")
    private String content;

    @com.aliyun.core.annotation.NameInMap("Direction")
    private String direction;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("Name")
    private String name;

    @com.aliyun.core.annotation.NameInMap("RecoveryPlanId")
    private String recoveryPlanId;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private DescribeRecoveryPlanResponseBody(Builder builder) {
        this.code = builder.code;
        this.content = builder.content;
        this.direction = builder.direction;
        this.message = builder.message;
        this.name = builder.name;
        this.recoveryPlanId = builder.recoveryPlanId;
        this.requestId = builder.requestId;
        this.status = builder.status;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeRecoveryPlanResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return content
     */
    public String getContent() {
        return this.content;
    }

    /**
     * @return direction
     */
    public String getDirection() {
        return this.direction;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return recoveryPlanId
     */
    public String getRecoveryPlanId() {
        return this.recoveryPlanId;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private String code; 
        private String content; 
        private String direction; 
        private String message; 
        private String name; 
        private String recoveryPlanId; 
        private String requestId; 
        private String status; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(DescribeRecoveryPlanResponseBody model) {
            this.code = model.code;
            this.content = model.content;
            this.direction = model.direction;
            this.message = model.message;
            this.name = model.name;
            this.recoveryPlanId = model.recoveryPlanId;
            this.requestId = model.requestId;
            this.status = model.status;
            this.success = model.success;
        } 

        /**
         * <p>The return code.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The details of the recovery plan.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *     &quot;groups&quot;: [
         *         {
         *             &quot;name&quot;: &quot;Group-1&quot;,
         *             &quot;id&quot;: &quot;Group-1&quot;,
         *             &quot;servers&quot;: [
         *                 {
         *                     &quot;name&quot;: &quot;sr-xxxxxxxxxxxxxxxxxx&quot;,
         *                     &quot;serverId&quot;: &quot;sr-xxxxxxxxxxxxxxxxxx&quot;,
         *                     &quot;testFailoverAction&quot;: {
         *                         &quot;eipAddressId&quot;: &quot;&quot;,
         *                         &quot;recoveryPostScriptContent&quot;: &quot;&quot;,
         *                         &quot;recoveryPostScriptType&quot;: &quot;POWERSHELL&quot;,
         *                         &quot;recoveryInstanceName&quot;: &quot;HDR_Recovery-sr-xxxxxxxxxxxxxxxxxx-tfo&quot;,
         *                         &quot;recoveryCpu&quot;: 2,
         *                         &quot;recoveryMemory&quot;: 4294967296,
         *                         &quot;recoveryUseEssd&quot;: false,
         *                         &quot;recoveryUseSsd&quot;: false,
         *                         &quot;recoveryReserveIp&quot;: false,
         *                         &quot;recoveryUseDhcp&quot;: true,
         *                         &quot;recoveryIpAddress&quot;: &quot;&quot;,
         *                         &quot;recoveryNetwork&quot;: &quot;vsw-xxxxxxxxxxxxxxxxxx&quot;
         *                     },
         *                     &quot;testCleanupAction&quot;: {},
         *                     &quot;changeRecoveryPointAction&quot;: {
         *                         &quot;eipAddressId&quot;: &quot;&quot;,
         *                         &quot;recoveryPostScriptContent&quot;: &quot;&quot;,
         *                         &quot;recoveryPostScriptType&quot;: &quot;POWERSHELL&quot;,
         *                         &quot;recoveryInstanceName&quot;: &quot;HDR_Recovery-sr-xxxxxxxxxxxxxxxxxx-cpr&quot;,
         *                         &quot;recoveryCpu&quot;: 2,
         *                         &quot;recoveryMemory&quot;: 4294967296,
         *                         &quot;recoveryUseEssd&quot;: false,
         *                         &quot;recoveryUseSsd&quot;: false,
         *                         &quot;recoveryReserveIp&quot;: false,
         *                         &quot;recoveryUseDhcp&quot;: true,
         *                         &quot;recoveryIpAddress&quot;: &quot;&quot;,
         *                         &quot;recoveryNetwork&quot;: &quot;vsw-xxxxxxxxxxxxxxxxxx&quot;
         *                     },
         *                     &quot;forcedFailoverAction&quot;: {
         *                         &quot;eipAddressId&quot;: &quot;&quot;,
         *                         &quot;recoveryPostScriptContent&quot;: &quot;&quot;,
         *                         &quot;recoveryPostScriptType&quot;: &quot;POWERSHELL&quot;,
         *                         &quot;recoveryInstanceName&quot;: &quot;HDR_Recovery-sr-xxxxxxxxxxxxxxxxxx-ffo&quot;,
         *                         &quot;recoveryCpu&quot;: 2,
         *                         &quot;recoveryMemory&quot;: 4294967296,
         *                         &quot;recoveryUseEssd&quot;: false,
         *                         &quot;recoveryUseSsd&quot;: false,
         *                         &quot;recoveryReserveIp&quot;: false,
         *                         &quot;recoveryUseDhcp&quot;: true,
         *                         &quot;recoveryIpAddress&quot;: &quot;&quot;,
         *                         &quot;recoveryNetwork&quot;: &quot;vsw-xxxxxxxxxxxxxxxxxx&quot;
         *                     }
         *                 }
         *             ]
         *         }
         *     ]
         * }</p>
         */
        public Builder content(String content) {
            this.content = content;
            return this;
        }

        /**
         * <p>The direction of the recovery plan. Valid value: <strong>forward</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>forward</p>
         */
        public Builder direction(String direction) {
            this.direction = direction;
            return this;
        }

        /**
         * <p>The returned message.</p>
         * 
         * <strong>example:</strong>
         * <p>successful</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The name of the recovery plan.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>The ID of the recovery plan.</p>
         * 
         * <strong>example:</strong>
         * <p>rp-xxxxxxxxxxxxxxxxxx</p>
         */
        public Builder recoveryPlanId(String recoveryPlanId) {
            this.recoveryPlanId = recoveryPlanId;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>6F3884EC-AECB-52EF-AFE3-BC13A9688DEB</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The status of the recovery plan. Valid values:</p>
         * <ul>
         * <li><strong>creating</strong>: Creating.</li>
         * <li><strong>updating</strong>: Updating.</li>
         * <li><strong>deleting</strong>: Deleting.</li>
         * <li><strong>failed</strong>: Failed.</li>
         * <li><strong>init</strong>: Initialized.</li>
         * <li><strong>running</strong>: Running.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>init</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>True</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public DescribeRecoveryPlanResponseBody build() {
            return new DescribeRecoveryPlanResponseBody(this);
        } 

    } 

}
