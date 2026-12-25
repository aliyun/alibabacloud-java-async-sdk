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
 * {@link EditTableAssetInfoRequest} extends {@link RequestModel}
 *
 * <p>EditTableAssetInfoRequest</p>
 */
public class EditTableAssetInfoRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AssetDescription")
    private String assetDescription;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DbId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String dbId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Summary")
    private String summary;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TableName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String tableName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Tid")
    private Long tid;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Title")
    private String title;

    private EditTableAssetInfoRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.assetDescription = builder.assetDescription;
        this.dbId = builder.dbId;
        this.summary = builder.summary;
        this.tableName = builder.tableName;
        this.tid = builder.tid;
        this.title = builder.title;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static EditTableAssetInfoRequest create() {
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
     * @return assetDescription
     */
    public String getAssetDescription() {
        return this.assetDescription;
    }

    /**
     * @return dbId
     */
    public String getDbId() {
        return this.dbId;
    }

    /**
     * @return summary
     */
    public String getSummary() {
        return this.summary;
    }

    /**
     * @return tableName
     */
    public String getTableName() {
        return this.tableName;
    }

    /**
     * @return tid
     */
    public Long getTid() {
        return this.tid;
    }

    /**
     * @return title
     */
    public String getTitle() {
        return this.title;
    }

    public static final class Builder extends Request.Builder<EditTableAssetInfoRequest, Builder> {
        private String regionId; 
        private String assetDescription; 
        private String dbId; 
        private String summary; 
        private String tableName; 
        private Long tid; 
        private String title; 

        private Builder() {
            super();
        } 

        private Builder(EditTableAssetInfoRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.assetDescription = request.assetDescription;
            this.dbId = request.dbId;
            this.summary = request.summary;
            this.tableName = request.tableName;
            this.tid = request.tid;
            this.title = request.title;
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
         * <p>The business description of the table (AI-enhanced description), which is used for semantic table search. If you leave this parameter empty, the original description is cleared.</p>
         * 
         * <strong>example:</strong>
         * <p>Stores basic user order information, including order status, amount, and shipping address</p>
         */
        public Builder assetDescription(String assetDescription) {
            this.putQueryParameter("AssetDescription", assetDescription);
            this.assetDescription = assetDescription;
            return this;
        }

        /**
         * <p>The database ID. You can call the <a href="https://help.aliyun.com/document_detail/141873.html">ListDatabases</a> operation to obtain the ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1***</p>
         */
        public Builder dbId(String dbId) {
            this.putQueryParameter("DbId", dbId);
            this.dbId = dbId;
            return this;
        }

        /**
         * <p>The business summary of the table, which is used for semantic table search. If you leave this parameter empty, the original summary is cleared.</p>
         * 
         * <strong>example:</strong>
         * <p>Primary order table</p>
         */
        public Builder summary(String summary) {
            this.putQueryParameter("Summary", summary);
            this.summary = summary;
            return this;
        }

        /**
         * <p>The table name.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>order_info</p>
         */
        public Builder tableName(String tableName) {
            this.putQueryParameter("TableName", tableName);
            this.tableName = tableName;
            return this;
        }

        /**
         * <p>The tenant ID.</p>
         * <blockquote>
         * <p>Move the pointer over the profile picture in the upper-right corner of the console to view the tenant ID. For more information, see <a href="https://help.aliyun.com/document_detail/181330.html">View tenant information</a>.</p>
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

        /**
         * <p>The Chinese name of the table. If you leave this parameter empty, the original value remains unchanged.</p>
         * 
         * <strong>example:</strong>
         * <p>Order information table</p>
         */
        public Builder title(String title) {
            this.putQueryParameter("Title", title);
            this.title = title;
            return this;
        }

        @Override
        public EditTableAssetInfoRequest build() {
            return new EditTableAssetInfoRequest(this);
        } 

    } 

}
