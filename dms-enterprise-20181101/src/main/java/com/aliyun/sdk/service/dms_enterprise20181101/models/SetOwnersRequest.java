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
 * {@link SetOwnersRequest} extends {@link RequestModel}
 *
 * <p>SetOwnersRequest</p>
 */
public class SetOwnersRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OwnerIds")
    @com.aliyun.core.annotation.Validation(required = true)
    private String ownerIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OwnerType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String ownerType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String resourceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Tid")
    private Long tid;

    private SetOwnersRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.ownerIds = builder.ownerIds;
        this.ownerType = builder.ownerType;
        this.resourceId = builder.resourceId;
        this.tid = builder.tid;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SetOwnersRequest create() {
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
     * @return ownerIds
     */
    public String getOwnerIds() {
        return this.ownerIds;
    }

    /**
     * @return ownerType
     */
    public String getOwnerType() {
        return this.ownerType;
    }

    /**
     * @return resourceId
     */
    public String getResourceId() {
        return this.resourceId;
    }

    /**
     * @return tid
     */
    public Long getTid() {
        return this.tid;
    }

    public static final class Builder extends Request.Builder<SetOwnersRequest, Builder> {
        private String regionId; 
        private String ownerIds; 
        private String ownerType; 
        private String resourceId; 
        private Long tid; 

        private Builder() {
            super();
        } 

        private Builder(SetOwnersRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.ownerIds = request.ownerIds;
            this.ownerType = request.ownerType;
            this.resourceId = request.resourceId;
            this.tid = request.tid;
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
         * <p>The user IDs of the owners. Separate multiple user IDs with commas (,). You can call the <a href="https://help.aliyun.com/document_detail/147098.html">GetUser</a> or <a href="https://help.aliyun.com/document_detail/141938.html">ListUsers</a> operation to obtain the value of UserId.</p>
         * <blockquote>
         * <p>The parameter name for the user ID is UserId.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>51****</p>
         */
        public Builder ownerIds(String ownerIds) {
            this.putQueryParameter("OwnerIds", ownerIds);
            this.ownerIds = ownerIds;
            return this;
        }

        /**
         * <p>The owner type. Valid values:</p>
         * <ul>
         * <li>INSTANCE: the owner of an instance.</li>
         * <li>DATABASE: the owner of a physical database.</li>
         * <li>LOGIC_DATABASE: the owner of a logical database.</li>
         * <li>TABLE: the owner of a physical table.</li>
         * <li>LOGIC_TABLE: the owner of a logical table.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>INSTANCE</p>
         */
        public Builder ownerType(String ownerType) {
            this.putQueryParameter("OwnerType", ownerType);
            this.ownerType = ownerType;
            return this;
        }

        /**
         * <p>The resource ID. The resource ID varies based on the owner type. The mappings between owner types and resource IDs are as follows:</p>
         * <ul>
         * <li>INSTANCE: the InstanceId of the instance. You can call the <a href="https://help.aliyun.com/document_detail/141936.html">ListInstances</a> operation to obtain the value of this parameter.</li>
         * <li>DATABASE: the DatabaseId of the physical database. You can call the <a href="https://help.aliyun.com/document_detail/141873.html">ListDatabases</a> operation to obtain the value of this parameter.</li>
         * <li>LOGIC_DATABASE: the DatabaseId of the logical database. You can call the <a href="https://help.aliyun.com/document_detail/141874.html">ListLogicDatabases</a> operation to obtain the value of this parameter.</li>
         * <li>TABLE: the TableId of the physical table. You can call the <a href="https://help.aliyun.com/document_detail/141878.html">ListTables</a> operation to obtain the value of this parameter.</li>
         * <li>LOGIC_TABLE: the TableId of the logical table. You can call the <a href="https://help.aliyun.com/document_detail/141875.html">ListLogicTables</a> operation to obtain the value of this parameter.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>174****</p>
         */
        public Builder resourceId(String resourceId) {
            this.putQueryParameter("ResourceId", resourceId);
            this.resourceId = resourceId;
            return this;
        }

        /**
         * <p>The tenant ID.</p>
         * <blockquote>
         * <p>Move the pointer over the profile picture in the upper-right corner of the page to view the tenant ID. For more information, see <a href="https://help.aliyun.com/document_detail/181330.html">View tenant information</a>.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>3***</p>
         */
        public Builder tid(Long tid) {
            this.putQueryParameter("Tid", tid);
            this.tid = tid;
            return this;
        }

        @Override
        public SetOwnersRequest build() {
            return new SetOwnersRequest(this);
        } 

    } 

}
