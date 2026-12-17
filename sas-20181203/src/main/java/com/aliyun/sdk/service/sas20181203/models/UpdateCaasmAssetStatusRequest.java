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
 * {@link UpdateCaasmAssetStatusRequest} extends {@link RequestModel}
 *
 * <p>UpdateCaasmAssetStatusRequest</p>
 */
public class UpdateCaasmAssetStatusRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BusinessSystem")
    @com.aliyun.core.annotation.Validation(maxLength = 256)
    private String businessSystem;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Category")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer category;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Criteria")
    private String criteria;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ExclusionReason")
    @com.aliyun.core.annotation.Validation(maxLength = 256)
    private String exclusionReason;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("HandleRelated")
    private Boolean handleRelated;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IdList")
    private java.util.List<Long> idList;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OwnerDepartment")
    @com.aliyun.core.annotation.Validation(maxLength = 256)
    private String ownerDepartment;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RelatedIpAssetIdList")
    private java.util.List<Long> relatedIpAssetIdList;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    private UpdateCaasmAssetStatusRequest(Builder builder) {
        super(builder);
        this.businessSystem = builder.businessSystem;
        this.category = builder.category;
        this.criteria = builder.criteria;
        this.exclusionReason = builder.exclusionReason;
        this.handleRelated = builder.handleRelated;
        this.idList = builder.idList;
        this.lang = builder.lang;
        this.ownerDepartment = builder.ownerDepartment;
        this.relatedIpAssetIdList = builder.relatedIpAssetIdList;
        this.status = builder.status;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateCaasmAssetStatusRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return businessSystem
     */
    public String getBusinessSystem() {
        return this.businessSystem;
    }

    /**
     * @return category
     */
    public Integer getCategory() {
        return this.category;
    }

    /**
     * @return criteria
     */
    public String getCriteria() {
        return this.criteria;
    }

    /**
     * @return exclusionReason
     */
    public String getExclusionReason() {
        return this.exclusionReason;
    }

    /**
     * @return handleRelated
     */
    public Boolean getHandleRelated() {
        return this.handleRelated;
    }

    /**
     * @return idList
     */
    public java.util.List<Long> getIdList() {
        return this.idList;
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    /**
     * @return ownerDepartment
     */
    public String getOwnerDepartment() {
        return this.ownerDepartment;
    }

    /**
     * @return relatedIpAssetIdList
     */
    public java.util.List<Long> getRelatedIpAssetIdList() {
        return this.relatedIpAssetIdList;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    public static final class Builder extends Request.Builder<UpdateCaasmAssetStatusRequest, Builder> {
        private String businessSystem; 
        private Integer category; 
        private String criteria; 
        private String exclusionReason; 
        private Boolean handleRelated; 
        private java.util.List<Long> idList; 
        private String lang; 
        private String ownerDepartment; 
        private java.util.List<Long> relatedIpAssetIdList; 
        private String status; 

        private Builder() {
            super();
        } 

        private Builder(UpdateCaasmAssetStatusRequest request) {
            super(request);
            this.businessSystem = request.businessSystem;
            this.category = request.category;
            this.criteria = request.criteria;
            this.exclusionReason = request.exclusionReason;
            this.handleRelated = request.handleRelated;
            this.idList = request.idList;
            this.lang = request.lang;
            this.ownerDepartment = request.ownerDepartment;
            this.relatedIpAssetIdList = request.relatedIpAssetIdList;
            this.status = request.status;
        } 

        /**
         * <p>The name of the business system to which the asset belongs. This parameter takes effect only for domain names (Category=0). Maximum length: 256 characters. If you do not specify this parameter, the value is not modified. If you specify an empty string, the value is cleared.</p>
         * 
         * <strong>example:</strong>
         * <p>E-commerce business system</p>
         */
        public Builder businessSystem(String businessSystem) {
            this.putQueryParameter("BusinessSystem", businessSystem);
            this.businessSystem = businessSystem;
            return this;
        }

        /**
         * <p>The asset category. This parameter is required. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: domain name.</li>
         * <li><strong>1</strong>: IP address.</li>
         * <li><strong>2</strong>: certificate.
         * If you specify other values, an invalid parameter error is returned.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder category(Integer category) {
            this.putQueryParameter("Category", category);
            this.category = category;
            return this;
        }

        /**
         * <p>The filter condition. The value is a JSON array string in the format of [{&quot;name&quot;:&quot;filter key&quot;,&quot;logicalExp&quot;:&quot;AND or OR&quot;,&quot;value&quot;:&quot;filter value&quot;}]. Filter keys include rootDomain, subDomain, relatedIp, ip, port, status, license, createTime, expireTime, and tagIdList. The default value of logicalExp is OR. An empty array <strong>[]</strong> indicates that all matching assets of the current tenant are selected. This parameter is ignored if IdList is specified. Batch status changes filtered by tag (tagIdList) are not supported.</p>
         * 
         * <strong>example:</strong>
         * <p>[]</p>
         */
        public Builder criteria(String criteria) {
            this.putQueryParameter("Criteria", criteria);
            this.criteria = criteria;
            return this;
        }

        /**
         * <p>The description of the exclusion reason. This parameter takes effect only for domain names (Category=0) and is required when you set the asset to an excluded status such as IGNORED or NOT_OWNED. Maximum length: 256 characters. If you do not specify this parameter, the value is not modified. If you specify an empty string, the value is cleared.</p>
         * 
         * <strong>example:</strong>
         * <p>Third-party hosted domain name, not owned by the company</p>
         */
        public Builder exclusionReason(String exclusionReason) {
            this.putQueryParameter("ExclusionReason", exclusionReason);
            this.exclusionReason = exclusionReason;
            return this;
        }

        /**
         * <p>Specifies whether to handle associated assets in a coordinated manner. Default value: false. Domain names are handled along with their associated IP addresses. IP addresses are handled along with their associated domain names. Certificates are handled along with their associated domain names. Coordinated handling is not performed for domain names whose Status is IGNORED or NOT_OWNED. If RelatedIpAssetIdList is explicitly specified, the coordinated handling is performed based on the exact selection.</p>
         */
        public Builder handleRelated(Boolean handleRelated) {
            this.putQueryParameter("HandleRelated", handleRelated);
            this.handleRelated = handleRelated;
            return this;
        }

        /**
         * <p>The list of asset record IDs to be processed. A maximum of 100 IDs are supported. If IdList is specified, the Criteria filter condition is ignored. If IdList is not specified, assets are selected based on Criteria. Batch processing automatically skips assets from cloud synchronization sources.</p>
         */
        public Builder idList(java.util.List<Long> idList) {
            this.putQueryParameter("IdList", idList);
            this.idList = idList;
            return this;
        }

        /**
         * <p>The language of the asset profile report that is asynchronously generated after the ownership is submitted. Valid values:</p>
         * <ul>
         * <li><strong>zh</strong>: Chinese.</li>
         * <li><strong>en</strong>: English.
         * If you do not specify this parameter, the user&quot;s preferred language is used.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>zh</p>
         */
        public Builder lang(String lang) {
            this.putQueryParameter("Lang", lang);
            this.lang = lang;
            return this;
        }

        /**
         * <p>The name of the department to which the asset belongs. This parameter takes effect only for domain names (Category=0). Maximum length: 256 characters. If you do not specify this parameter, the value is not modified. If you specify an empty string, the value is cleared.</p>
         * 
         * <strong>example:</strong>
         * <p>Security O&amp;M Department</p>
         */
        public Builder ownerDepartment(String ownerDepartment) {
            this.putQueryParameter("OwnerDepartment", ownerDepartment);
            this.ownerDepartment = ownerDepartment;
            return this;
        }

        /**
         * <p>The list of associated IP asset IDs whose ownership needs to be synchronously updated. A maximum of 100 IDs are supported. This parameter is supported only for single domain name operations. You must specify Status and exactly one domain name in IdList. You can only select IP assets that are directly resolved from the domain name. An empty array indicates that no associated assets are synchronously processed. If you do not specify this parameter and HandleRelated is set to true, all recommended IP addresses are synchronously processed.</p>
         */
        public Builder relatedIpAssetIdList(java.util.List<Long> relatedIpAssetIdList) {
            this.putQueryParameter("RelatedIpAssetIdList", relatedIpAssetIdList);
            this.relatedIpAssetIdList = relatedIpAssetIdList;
            return this;
        }

        /**
         * <p>The target asset status. Valid values:</p>
         * <ul>
         * <li><strong>ASSIGNED</strong>: assigned. The Attack Surface Management feature must be enabled. Otherwise, an unsupported operation error is returned.</li>
         * <li><strong>UNCONFIRMED</strong>: unconfirmed.</li>
         * <li><strong>UNDER_INVESTIGATION</strong>: under investigation.</li>
         * <li><strong>IGNORED</strong>: ignored.</li>
         * <li><strong>NOT_OWNED</strong>: not owned by the company. This value is supported only for domain names (Category=0).
         * When the status is IGNORED or NOT_OWNED, the ownership of associated IP addresses is not synchronously modified. For domain names, you can leave Status empty to update only the ownership information.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ASSIGNED</p>
         */
        public Builder status(String status) {
            this.putQueryParameter("Status", status);
            this.status = status;
            return this;
        }

        @Override
        public UpdateCaasmAssetStatusRequest build() {
            return new UpdateCaasmAssetStatusRequest(this);
        } 

    } 

}
