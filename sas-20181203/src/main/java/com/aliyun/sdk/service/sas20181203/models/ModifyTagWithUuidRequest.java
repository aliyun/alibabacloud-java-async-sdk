// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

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
 * {@link ModifyTagWithUuidRequest} extends {@link RequestModel}
 *
 * <p>ModifyTagWithUuidRequest</p>
 */
public class ModifyTagWithUuidRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MachineTypes")
    private String machineTypes;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TagId")
    private String tagId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TagList")
    @com.aliyun.core.annotation.Validation(required = true)
    private String tagList;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Target")
    private String target;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UuidList")
    private String uuidList;

    private ModifyTagWithUuidRequest(Builder builder) {
        super(builder);
        this.machineTypes = builder.machineTypes;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.tagId = builder.tagId;
        this.tagList = builder.tagList;
        this.target = builder.target;
        this.uuidList = builder.uuidList;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifyTagWithUuidRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return machineTypes
     */
    public String getMachineTypes() {
        return this.machineTypes;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    /**
     * @return tagId
     */
    public String getTagId() {
        return this.tagId;
    }

    /**
     * @return tagList
     */
    public String getTagList() {
        return this.tagList;
    }

    /**
     * @return target
     */
    public String getTarget() {
        return this.target;
    }

    /**
     * @return uuidList
     */
    public String getUuidList() {
        return this.uuidList;
    }

    public static final class Builder extends Request.Builder<ModifyTagWithUuidRequest, Builder> {
        private String machineTypes; 
        private Long resourceDirectoryAccountId; 
        private String tagId; 
        private String tagList; 
        private String target; 
        private String uuidList; 

        private Builder() {
            super();
        } 

        private Builder(ModifyTagWithUuidRequest request) {
            super(request);
            this.machineTypes = request.machineTypes;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.tagId = request.tagId;
            this.tagList = request.tagList;
            this.target = request.target;
            this.uuidList = request.uuidList;
        } 

        /**
         * <p>The type of the asset to be modified. Valid values:</p>
         * <ul>
         * <li><strong>ecs</strong>: servers, including Alibaba Cloud and non-Alibaba Cloud servers.</li>
         * <li><strong>cloud_product</strong>: cloud services.</li>
         * </ul>
         * <blockquote>
         * <p>If you do not specify this parameter, the default asset type is <strong>ecs</strong>.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>ecs</p>
         */
        public Builder machineTypes(String machineTypes) {
            this.putQueryParameter("MachineTypes", machineTypes);
            this.machineTypes = machineTypes;
            return this;
        }

        /**
         * <p>The ID of the member account (Alibaba Cloud account) in the resource folder.</p>
         * <blockquote>
         * <p>You can call the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>127608589417****</p>
         */
        public Builder resourceDirectoryAccountId(Long resourceDirectoryAccountId) {
            this.putQueryParameter("ResourceDirectoryAccountId", resourceDirectoryAccountId);
            this.resourceDirectoryAccountId = resourceDirectoryAccountId;
            return this;
        }

        /**
         * <p>The ID of the tag to be modified.</p>
         * <blockquote>
         * <p>You can call the <a href="~~DescribeGroupedTags~~">DescribeGroupedTags</a> operation to query the ID of the asset tag.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>3897941</p>
         */
        public Builder tagId(String tagId) {
            this.putQueryParameter("TagId", tagId);
            this.tagId = tagId;
            return this;
        }

        /**
         * <p>The list of names of the tags to be modified. Separate multiple tag names with commas (,).</p>
         * <blockquote>
         * <p>You can call the <a href="~~DescribeGroupedTags~~">DescribeGroupedTags</a> operation to query the list of names of the asset tags.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ac,ad</p>
         */
        public Builder tagList(String tagList) {
            this.putQueryParameter("TagList", tagList);
            this.tagList = tagList;
            return this;
        }

        /**
         * <p>The configuration information of the servers for host asset tag management. This parameter is in JSON format and includes the following fields:</p>
         * <ul>
         * <li><strong>Target</strong>: the UUID of the server to be added or removed.</li>
         * <li><strong>targetType</strong>: the add mode for effective assets. Valid values:<ul>
         * <li><strong>uuid</strong>: Add by single server.</li>
         * <li><strong>groupId</strong>: Add by server group.</li>
         * </ul>
         * </li>
         * <li><strong>flag</strong>: the specific operation on the asset. Valid values:<ul>
         * <li><strong>del</strong>: Remove the server from the rule.</li>
         * <li><strong>add</strong>: Add the server to the rule.</li>
         * </ul>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;target&quot;:&quot;inet-7c676676-06fa-432e-90fb-b802e5d6****&quot;,&quot;targetType&quot;:&quot;uuid&quot;,&quot;flag&quot;:&quot;add&quot;}]</p>
         */
        public Builder target(String target) {
            this.putQueryParameter("Target", target);
            this.target = target;
            return this;
        }

        /**
         * <p>The list of UUIDs of the asset instances under the tag to be modified. Separate multiple UUIDs with commas (,).</p>
         * <blockquote>
         * <p>You can call the <a href="~~DescribeCloudCenterInstances~~">DescribeCloudCenterInstances</a> operation to query the list of UUIDs of the asset instances under the asset tag. If this parameter is left empty, all asset instances under the tag specified by the <strong>TagList</strong> parameter are cleared.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>e2737dc3-78f4-4653-a986-dc5fad4b****,c189f0e3-df22-42d5-a73d-02c05667****</p>
         */
        public Builder uuidList(String uuidList) {
            this.putQueryParameter("UuidList", uuidList);
            this.uuidList = uuidList;
            return this;
        }

        @Override
        public ModifyTagWithUuidRequest build() {
            return new ModifyTagWithUuidRequest(this);
        } 

    } 

}
