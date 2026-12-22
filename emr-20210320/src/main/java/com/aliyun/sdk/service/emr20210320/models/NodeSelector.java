// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.emr20210320.models;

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
 * {@link NodeSelector} extends {@link TeaModel}
 *
 * <p>NodeSelector</p>
 */
public class NodeSelector extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("NodeGroupId")
    @Deprecated
    private String nodeGroupId;

    @com.aliyun.core.annotation.NameInMap("NodeGroupIds")
    private java.util.List<String> nodeGroupIds;

    @com.aliyun.core.annotation.NameInMap("NodeGroupName")
    @Deprecated
    private String nodeGroupName;

    @com.aliyun.core.annotation.NameInMap("NodeGroupNames")
    private java.util.List<String> nodeGroupNames;

    @com.aliyun.core.annotation.NameInMap("NodeGroupTypes")
    private java.util.List<String> nodeGroupTypes;

    @com.aliyun.core.annotation.NameInMap("NodeNames")
    private java.util.List<String> nodeNames;

    @com.aliyun.core.annotation.NameInMap("NodeSelectType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String nodeSelectType;

    private NodeSelector(Builder builder) {
        this.nodeGroupId = builder.nodeGroupId;
        this.nodeGroupIds = builder.nodeGroupIds;
        this.nodeGroupName = builder.nodeGroupName;
        this.nodeGroupNames = builder.nodeGroupNames;
        this.nodeGroupTypes = builder.nodeGroupTypes;
        this.nodeNames = builder.nodeNames;
        this.nodeSelectType = builder.nodeSelectType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static NodeSelector create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return nodeGroupId
     */
    public String getNodeGroupId() {
        return this.nodeGroupId;
    }

    /**
     * @return nodeGroupIds
     */
    public java.util.List<String> getNodeGroupIds() {
        return this.nodeGroupIds;
    }

    /**
     * @return nodeGroupName
     */
    public String getNodeGroupName() {
        return this.nodeGroupName;
    }

    /**
     * @return nodeGroupNames
     */
    public java.util.List<String> getNodeGroupNames() {
        return this.nodeGroupNames;
    }

    /**
     * @return nodeGroupTypes
     */
    public java.util.List<String> getNodeGroupTypes() {
        return this.nodeGroupTypes;
    }

    /**
     * @return nodeNames
     */
    public java.util.List<String> getNodeNames() {
        return this.nodeNames;
    }

    /**
     * @return nodeSelectType
     */
    public String getNodeSelectType() {
        return this.nodeSelectType;
    }

    public static final class Builder {
        private String nodeGroupId; 
        private java.util.List<String> nodeGroupIds; 
        private String nodeGroupName; 
        private java.util.List<String> nodeGroupNames; 
        private java.util.List<String> nodeGroupTypes; 
        private java.util.List<String> nodeNames; 
        private String nodeSelectType; 

        private Builder() {
        } 

        private Builder(NodeSelector model) {
            this.nodeGroupId = model.nodeGroupId;
            this.nodeGroupIds = model.nodeGroupIds;
            this.nodeGroupName = model.nodeGroupName;
            this.nodeGroupNames = model.nodeGroupNames;
            this.nodeGroupTypes = model.nodeGroupTypes;
            this.nodeNames = model.nodeNames;
            this.nodeSelectType = model.nodeSelectType;
        } 

        /**
         * <p><strong>[Deprecated]</strong> This parameter is deprecated and replaced by the NodeGroupIds parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>ng-869471354ecd****</p>
         */
        public Builder nodeGroupId(String nodeGroupId) {
            this.nodeGroupId = nodeGroupId;
            return this;
        }

        /**
         * <p>The array of node group IDs.</p>
         */
        public Builder nodeGroupIds(java.util.List<String> nodeGroupIds) {
            this.nodeGroupIds = nodeGroupIds;
            return this;
        }

        /**
         * <p><strong>[Deprecated]</strong> This parameter is deprecated and replaced by NodeGroupNames.</p>
         * 
         * <strong>example:</strong>
         * <p>master-1</p>
         */
        public Builder nodeGroupName(String nodeGroupName) {
            this.nodeGroupName = nodeGroupName;
            return this;
        }

        /**
         * <p>The array of node group names.</p>
         */
        public Builder nodeGroupNames(java.util.List<String> nodeGroupNames) {
            this.nodeGroupNames = nodeGroupNames;
            return this;
        }

        /**
         * <p>The node group types. This parameter takes effect when NodeSelectType is set to NODE_GROUP and the NodeGroupId parameter is empty. Valid values of N: 0 to 10.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;CORE&quot;,&quot;TASK&quot;]</p>
         */
        public Builder nodeGroupTypes(java.util.List<String> nodeGroupTypes) {
            this.nodeGroupTypes = nodeGroupTypes;
            return this;
        }

        /**
         * <p>The list of node names. This parameter takes effect when NodeSelectType is set to NODE.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;core1-1&quot;]</p>
         */
        public Builder nodeNames(java.util.List<String> nodeNames) {
            this.nodeNames = nodeNames;
            return this;
        }

        /**
         * <p>The node selection type. Valid values:</p>
         * <ul>
         * <li>CLUSTER: cluster</li>
         * <li>NODE_GROUP: node group</li>
         * <li>NODE: node</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>CLUSTER</p>
         */
        public Builder nodeSelectType(String nodeSelectType) {
            this.nodeSelectType = nodeSelectType;
            return this;
        }

        public NodeSelector build() {
            return new NodeSelector(this);
        } 

    } 

}
