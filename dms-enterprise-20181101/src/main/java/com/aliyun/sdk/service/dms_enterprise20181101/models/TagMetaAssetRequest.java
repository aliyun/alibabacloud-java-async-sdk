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
 * {@link TagMetaAssetRequest} extends {@link RequestModel}
 *
 * <p>TagMetaAssetRequest</p>
 */
public class TagMetaAssetRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CreateTagIfNotExists")
    @com.aliyun.core.annotation.Validation(required = true)
    private Boolean createTagIfNotExists;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MetaItems")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<MetaItems> metaItems;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MetaType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String metaType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TagName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String tagName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TagSpread")
    @com.aliyun.core.annotation.Validation(required = true)
    private Boolean tagSpread;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Tid")
    @com.aliyun.core.annotation.Validation(minimum = 1)
    private Long tid;

    private TagMetaAssetRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.createTagIfNotExists = builder.createTagIfNotExists;
        this.metaItems = builder.metaItems;
        this.metaType = builder.metaType;
        this.tagName = builder.tagName;
        this.tagSpread = builder.tagSpread;
        this.tid = builder.tid;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static TagMetaAssetRequest create() {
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
     * @return createTagIfNotExists
     */
    public Boolean getCreateTagIfNotExists() {
        return this.createTagIfNotExists;
    }

    /**
     * @return metaItems
     */
    public java.util.List<MetaItems> getMetaItems() {
        return this.metaItems;
    }

    /**
     * @return metaType
     */
    public String getMetaType() {
        return this.metaType;
    }

    /**
     * @return tagName
     */
    public String getTagName() {
        return this.tagName;
    }

    /**
     * @return tagSpread
     */
    public Boolean getTagSpread() {
        return this.tagSpread;
    }

    /**
     * @return tid
     */
    public Long getTid() {
        return this.tid;
    }

    public static final class Builder extends Request.Builder<TagMetaAssetRequest, Builder> {
        private String regionId; 
        private Boolean createTagIfNotExists; 
        private java.util.List<MetaItems> metaItems; 
        private String metaType; 
        private String tagName; 
        private Boolean tagSpread; 
        private Long tid; 

        private Builder() {
            super();
        } 

        private Builder(TagMetaAssetRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.createTagIfNotExists = request.createTagIfNotExists;
            this.metaItems = request.metaItems;
            this.metaType = request.metaType;
            this.tagName = request.tagName;
            this.tagSpread = request.tagSpread;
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
         * <p>Specifies whether to enable automatic creation of the label if it does not exist. Valid values:</p>
         * <ul>
         * <li>true: Enables automatic creation of the label.</li>
         * <li>false: Does not enable automatic creation of the label.</li>
         * </ul>
         * <p>Set the value to true in DataAgent scenarios.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder createTagIfNotExists(Boolean createTagIfNotExists) {
            this.putQueryParameter("CreateTagIfNotExists", createTagIfNotExists);
            this.createTagIfNotExists = createTagIfNotExists;
            return this;
        }

        /**
         * <p>The list of table assets to which the tag is bound. Specify the list in JSON array format. Each element specifies a table by using MetaId.</p>
         * <p>This parameter is required.</p>
         */
        public Builder metaItems(java.util.List<MetaItems> metaItems) {
            String metaItemsShrink = shrink(metaItems, "MetaItems", "json");
            this.putQueryParameter("MetaItems", metaItemsShrink);
            this.metaItems = metaItems;
            return this;
        }

        /**
         * <p>The Asset Type to which the label is attached. Set the value to META_TABLE, which indicates a table asset.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>META_TABLE</p>
         */
        public Builder metaType(String metaType) {
            this.putQueryParameter("MetaType", metaType);
            this.metaType = metaType;
            return this;
        }

        /**
         * <p>The tag name. In DataAgent workspace scenarios, use the following format: <code>sys::DMS-DA::${DataAgentRegionId}::space:${DataAgentWorkspaceId}</code>. DataAgentRegionId is the region ID of DataAgent, and DataAgentWorkspaceId is the workspace ID. Use the same TagName when adding and querying the database and table information of the same workspace.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>sys::DMS-DA::cn-hangzhou::space:2vv52gg2ooqqea518c2mp4dbq</p>
         */
        public Builder tagName(String tagName) {
            this.putQueryParameter("TagName", tagName);
            this.tagName = tagName;
            return this;
        }

        /**
         * <p>Specifies whether to propagate the tag. Valid values:</p>
         * <ul>
         * <li>true: The tag of the table asset is propagated upward to the parent database.</li>
         * <li>false: The tag is not propagated.</li>
         * </ul>
         * <p>Set the value to true in DataAgent scenarios so that the parent database can be obtained by querying the database list through ListTagMetaAsset.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder tagSpread(Boolean tagSpread) {
            this.putQueryParameter("TagSpread", tagSpread);
            this.tagSpread = tagSpread;
            return this;
        }

        /**
         * <p>The tenant ID.</p>
         * <blockquote>
         * <p>You can obtain the tenant ID by moving the pointer over the profile picture in the upper-right corner of the console. For more information, see <a href="https://help.aliyun.com/document_detail/181330.html">View tenant information</a>.</p>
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
        public TagMetaAssetRequest build() {
            return new TagMetaAssetRequest(this);
        } 

    } 

    /**
     * 
     * {@link TagMetaAssetRequest} extends {@link TeaModel}
     *
     * <p>TagMetaAssetRequest</p>
     */
    public static class MetaItems extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("MetaId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String metaId;

        private MetaItems(Builder builder) {
            this.metaId = builder.metaId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static MetaItems create() {
            return builder().build();
        }

        /**
         * @return metaId
         */
        public String getMetaId() {
            return this.metaId;
        }

        public static final class Builder {
            private String metaId; 

            private Builder() {
            } 

            private Builder(MetaItems model) {
                this.metaId = model.metaId;
            } 

            /**
             * <p>The identifier of the table asset. When MetaType is set to META_TABLE, the format is <code>dbId,tableFullName</code>, where dbId is the DMS database ID and tableFullName is the table name. For SQL Server tables, use <code>schema name.table name</code> as the tableFullName.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>67040567,slice_snapshot_intervals_2025_11_03</p>
             */
            public Builder metaId(String metaId) {
                this.metaId = metaId;
                return this;
            }

            public MetaItems build() {
                return new MetaItems(this);
            } 

        } 

    }
}
