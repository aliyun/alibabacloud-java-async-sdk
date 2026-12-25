// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dms_enterprise20181101.models;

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
 * {@link UpdateTaskContentV2Request} extends {@link RequestModel}
 *
 * <p>UpdateTaskContentV2Request</p>
 */
public class UpdateTaskContentV2Request extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("NodeContent")
    private String nodeContent;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NodeId")
    private String nodeId;

    private UpdateTaskContentV2Request(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.nodeContent = builder.nodeContent;
        this.nodeId = builder.nodeId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateTaskContentV2Request create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return nodeContent
     */
    public String getNodeContent() {
        return this.nodeContent;
    }

    /**
     * @return nodeId
     */
    public String getNodeId() {
        return this.nodeId;
    }

    public static final class Builder extends Request.Builder<UpdateTaskContentV2Request, Builder> {
        private String regionId; 
        private String nodeContent; 
        private String nodeId; 

        private Builder() {
            super();
        } 

        private Builder(UpdateTaskContentV2Request request) {
            super(request);
            this.regionId = request.regionId;
            this.nodeContent = request.nodeContent;
            this.nodeId = request.nodeId;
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
         * <p>The updated configuration content of the node.</p>
         * <blockquote>
         * <p>If the SQL type in the configuration content is SELECT, convert it to INSERT or CREATE.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>{ &quot;dbId&quot;: 521****, &quot;sql&quot;:&quot; INSERT/CREATE SQL&quot;,   &quot;dbType&quot;:&quot;mysql&quot; }</p>
         */
        public Builder nodeContent(String nodeContent) {
            this.putBodyParameter("NodeContent", nodeContent);
            this.nodeContent = nodeContent;
            return this;
        }

        /**
         * <p>The ID of the node. You can call the <a href="https://help.aliyun.com/document_detail/424711.html">GetTaskInstanceRelation</a> API operation to obtain the value of this parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>449***</p>
         */
        public Builder nodeId(String nodeId) {
            this.putQueryParameter("NodeId", nodeId);
            this.nodeId = nodeId;
            return this;
        }

        @Override
        public UpdateTaskContentV2Request build() {
            return new UpdateTaskContentV2Request(this);
        } 

    } 

}
