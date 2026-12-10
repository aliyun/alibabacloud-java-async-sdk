// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.rds20140815.models;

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
 * {@link DescribeSQLCatalogTemplateRequest} extends {@link RequestModel}
 *
 * <p>DescribeSQLCatalogTemplateRequest</p>
 */
public class DescribeSQLCatalogTemplateRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DBInstanceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String DBInstanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IncludeAnomalyEvidence")
    private Boolean includeAnomalyEvidence;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IncludeSQL")
    private Boolean includeSQL;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TemplateId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String templateId;

    private DescribeSQLCatalogTemplateRequest(Builder builder) {
        super(builder);
        this.DBInstanceId = builder.DBInstanceId;
        this.includeAnomalyEvidence = builder.includeAnomalyEvidence;
        this.includeSQL = builder.includeSQL;
        this.regionId = builder.regionId;
        this.templateId = builder.templateId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeSQLCatalogTemplateRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return DBInstanceId
     */
    public String getDBInstanceId() {
        return this.DBInstanceId;
    }

    /**
     * @return includeAnomalyEvidence
     */
    public Boolean getIncludeAnomalyEvidence() {
        return this.includeAnomalyEvidence;
    }

    /**
     * @return includeSQL
     */
    public Boolean getIncludeSQL() {
        return this.includeSQL;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return templateId
     */
    public String getTemplateId() {
        return this.templateId;
    }

    public static final class Builder extends Request.Builder<DescribeSQLCatalogTemplateRequest, Builder> {
        private String DBInstanceId; 
        private Boolean includeAnomalyEvidence; 
        private Boolean includeSQL; 
        private String regionId; 
        private String templateId; 

        private Builder() {
            super();
        } 

        private Builder(DescribeSQLCatalogTemplateRequest request) {
            super(request);
            this.DBInstanceId = request.DBInstanceId;
            this.includeAnomalyEvidence = request.includeAnomalyEvidence;
            this.includeSQL = request.includeSQL;
            this.regionId = request.regionId;
            this.templateId = request.templateId;
        } 

        /**
         * <p>The ID of the ApsaraDB RDS instance.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>rm-example</p>
         */
        public Builder DBInstanceId(String DBInstanceId) {
            this.putQueryParameter("DBInstanceId", DBInstanceId);
            this.DBInstanceId = DBInstanceId;
            return this;
        }

        /**
         * <p>Specifies whether to return anomaly evidence. Default value: false.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder includeAnomalyEvidence(Boolean includeAnomalyEvidence) {
            this.putQueryParameter("IncludeAnomalyEvidence", includeAnomalyEvidence);
            this.includeAnomalyEvidence = includeAnomalyEvidence;
            return this;
        }

        /**
         * <p>Specifies whether to return the template body. Default value: false. Enable this parameter only when necessary.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder includeSQL(Boolean includeSQL) {
            this.putQueryParameter("IncludeSQL", includeSQL);
            this.includeSQL = includeSQL;
            return this;
        }

        /**
         * <p>The ID of the region where the instance resides. The request uses the ApsaraDB RDS endpoint of this region.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing</p>
         */
        public Builder regionId(String regionId) {
            this.putQueryParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The ID of the SQL template.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>t2_aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa</p>
         */
        public Builder templateId(String templateId) {
            this.putQueryParameter("TemplateId", templateId);
            this.templateId = templateId;
            return this;
        }

        @Override
        public DescribeSQLCatalogTemplateRequest build() {
            return new DescribeSQLCatalogTemplateRequest(this);
        } 

    } 

}
