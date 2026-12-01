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
 * {@link CreateRecoveryPlanRequest} extends {@link RequestModel}
 *
 * <p>CreateRecoveryPlanRequest</p>
 */
public class CreateRecoveryPlanRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Content")
    private String content;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Direction")
    private String direction;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Name")
    private String name;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SitePairId")
    private String sitePairId;

    private CreateRecoveryPlanRequest(Builder builder) {
        super(builder);
        this.content = builder.content;
        this.direction = builder.direction;
        this.name = builder.name;
        this.sitePairId = builder.sitePairId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateRecoveryPlanRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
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
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return sitePairId
     */
    public String getSitePairId() {
        return this.sitePairId;
    }

    public static final class Builder extends Request.Builder<CreateRecoveryPlanRequest, Builder> {
        private String content; 
        private String direction; 
        private String name; 
        private String sitePairId; 

        private Builder() {
            super();
        } 

        private Builder(CreateRecoveryPlanRequest request) {
            super(request);
            this.content = request.content;
            this.direction = request.direction;
            this.name = request.name;
            this.sitePairId = request.sitePairId;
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
            this.putQueryParameter("Content", content);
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
            this.putQueryParameter("Direction", direction);
            this.direction = direction;
            return this;
        }

        /**
         * <p>The name of the recovery plan.</p>
         * 
         * <strong>example:</strong>
         * <p>test1</p>
         */
        public Builder name(String name) {
            this.putQueryParameter("Name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The site pair ID.</p>
         * 
         * <strong>example:</strong>
         * <p>s-xxxxxxxxxxxxxxxxxx</p>
         */
        public Builder sitePairId(String sitePairId) {
            this.putQueryParameter("SitePairId", sitePairId);
            this.sitePairId = sitePairId;
            return this;
        }

        @Override
        public CreateRecoveryPlanRequest build() {
            return new CreateRecoveryPlanRequest(this);
        } 

    } 

}
