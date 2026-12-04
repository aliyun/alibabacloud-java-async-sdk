// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.starrocks20221019.models;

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
 * {@link DescribeTimeTriggerScalingRulesRequest} extends {@link RequestModel}
 *
 * <p>DescribeTimeTriggerScalingRulesRequest</p>
 */
public class DescribeTimeTriggerScalingRulesRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NodeGroupId")
    private String nodeGroupId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("instanceId")
    private String instanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("previewRule")
    private String previewRule;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("schemaVersion")
    private Integer schemaVersion;

    private DescribeTimeTriggerScalingRulesRequest(Builder builder) {
        super(builder);
        this.requestId = builder.requestId;
        this.regionId = builder.regionId;
        this.nodeGroupId = builder.nodeGroupId;
        this.instanceId = builder.instanceId;
        this.previewRule = builder.previewRule;
        this.schemaVersion = builder.schemaVersion;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeTimeTriggerScalingRulesRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return nodeGroupId
     */
    public String getNodeGroupId() {
        return this.nodeGroupId;
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
    }

    /**
     * @return previewRule
     */
    public String getPreviewRule() {
        return this.previewRule;
    }

    /**
     * @return schemaVersion
     */
    public Integer getSchemaVersion() {
        return this.schemaVersion;
    }

    public static final class Builder extends Request.Builder<DescribeTimeTriggerScalingRulesRequest, Builder> {
        private String requestId; 
        private String regionId; 
        private String nodeGroupId; 
        private String instanceId; 
        private String previewRule; 
        private Integer schemaVersion; 

        private Builder() {
            super();
        } 

        private Builder(DescribeTimeTriggerScalingRulesRequest request) {
            super(request);
            this.requestId = request.requestId;
            this.regionId = request.regionId;
            this.nodeGroupId = request.nodeGroupId;
            this.instanceId = request.instanceId;
            this.previewRule = request.previewRule;
            this.schemaVersion = request.schemaVersion;
        } 

        /**
         * RequestId.
         */
        public Builder requestId(String requestId) {
            this.putHostParameter("RequestId", requestId);
            this.requestId = requestId;
            return this;
        }

        /**
         * RegionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The ID of the compute group.</p>
         * 
         * <strong>example:</strong>
         * <p>ng-d332aa8bca48****</p>
         */
        public Builder nodeGroupId(String nodeGroupId) {
            this.putQueryParameter("NodeGroupId", nodeGroupId);
            this.nodeGroupId = nodeGroupId;
            return this;
        }

        /**
         * <p>The ID of the cluster instance.</p>
         * 
         * <strong>example:</strong>
         * <p>c-1234567890abcdef</p>
         */
        public Builder instanceId(String instanceId) {
            this.putQueryParameter("instanceId", instanceId);
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>The JSON string of the TIME rule to preview. When previewing the rule, you must also specify the instanceId, NodeGroupId, and the schemaVersion that supports the rule.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;schemaVersion&quot;:4,&quot;scalingRuleName&quot;:&quot;preview-example&quot;,&quot;nodeNumber&quot;:1,&quot;schedule&quot;:{&quot;frequency&quot;:&quot;ONCE&quot;,&quot;timeZone&quot;:&quot;Asia/Shanghai&quot;,&quot;start&quot;:{&quot;date&quot;:&quot;2026-12-03&quot;,&quot;time&quot;:&quot;17:00&quot;},&quot;duration&quot;:{&quot;value&quot;:10,&quot;unit&quot;:&quot;MINUTE&quot;}}}</p>
         */
        public Builder previewRule(String previewRule) {
            this.putQueryParameter("previewRule", previewRule);
            this.previewRule = previewRule;
            return this;
        }

        /**
         * <p>The protocol version of the scheduled scaling rule.</p>
         * 
         * <strong>example:</strong>
         * <p>4</p>
         */
        public Builder schemaVersion(Integer schemaVersion) {
            this.putQueryParameter("schemaVersion", schemaVersion);
            this.schemaVersion = schemaVersion;
            return this;
        }

        @Override
        public DescribeTimeTriggerScalingRulesRequest build() {
            return new DescribeTimeTriggerScalingRulesRequest(this);
        } 

    } 

}
