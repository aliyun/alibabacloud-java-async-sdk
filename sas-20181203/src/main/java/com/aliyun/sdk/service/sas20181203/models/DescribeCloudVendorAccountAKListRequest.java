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
 * {@link DescribeCloudVendorAccountAKListRequest} extends {@link RequestModel}
 *
 * <p>DescribeCloudVendorAccountAKListRequest</p>
 */
public class DescribeCloudVendorAccountAKListRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AuthIds")
    private String authIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CurrentPage")
    private Integer currentPage;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Status")
    private Integer status;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SubAccountName")
    private String subAccountName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Vendor")
    private String vendor;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("VendorAuthAlias")
    private String vendorAuthAlias;

    private DescribeCloudVendorAccountAKListRequest(Builder builder) {
        super(builder);
        this.authIds = builder.authIds;
        this.currentPage = builder.currentPage;
        this.lang = builder.lang;
        this.pageSize = builder.pageSize;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.status = builder.status;
        this.subAccountName = builder.subAccountName;
        this.vendor = builder.vendor;
        this.vendorAuthAlias = builder.vendorAuthAlias;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeCloudVendorAccountAKListRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return authIds
     */
    public String getAuthIds() {
        return this.authIds;
    }

    /**
     * @return currentPage
     */
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    /**
     * @return status
     */
    public Integer getStatus() {
        return this.status;
    }

    /**
     * @return subAccountName
     */
    public String getSubAccountName() {
        return this.subAccountName;
    }

    /**
     * @return vendor
     */
    public String getVendor() {
        return this.vendor;
    }

    /**
     * @return vendorAuthAlias
     */
    public String getVendorAuthAlias() {
        return this.vendorAuthAlias;
    }

    public static final class Builder extends Request.Builder<DescribeCloudVendorAccountAKListRequest, Builder> {
        private String authIds; 
        private Integer currentPage; 
        private String lang; 
        private Integer pageSize; 
        private Long resourceDirectoryAccountId; 
        private Integer status; 
        private String subAccountName; 
        private String vendor; 
        private String vendorAuthAlias; 

        private Builder() {
            super();
        } 

        private Builder(DescribeCloudVendorAccountAKListRequest request) {
            super(request);
            this.authIds = request.authIds;
            this.currentPage = request.currentPage;
            this.lang = request.lang;
            this.pageSize = request.pageSize;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.status = request.status;
            this.subAccountName = request.subAccountName;
            this.vendor = request.vendor;
            this.vendorAuthAlias = request.vendorAuthAlias;
        } 

        /**
         * <p>The unique ID of the AK.</p>
         * 
         * <strong>example:</strong>
         * <p>2624</p>
         */
        public Builder authIds(String authIds) {
            this.putQueryParameter("AuthIds", authIds);
            this.authIds = authIds;
            return this;
        }

        /**
         * <p>The page number of the current page in a paging query. Default value: 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder currentPage(Integer currentPage) {
            this.putQueryParameter("CurrentPage", currentPage);
            this.currentPage = currentPage;
            return this;
        }

        /**
         * <p>The language of the request and response. Default value: <strong>zh</strong>. Valid values:</p>
         * <ul>
         * <li><strong>zh</strong>: Chinese.</li>
         * <li><strong>en</strong>: English.</li>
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
         * <p>The maximum number of entries to return on each page in a paging query. Default value: 20.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.putQueryParameter("PageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account).</p>
         * <blockquote>
         * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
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
         * <p>The status of the AK. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: Enabled.</li>
         * <li><strong>1</strong>: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder status(Integer status) {
            this.putQueryParameter("Status", status);
            this.status = status;
            return this;
        }

        /**
         * <p>The username of the sub-account of the cloud vendor to which the AK belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>AlibabaCloud_***</p>
         */
        public Builder subAccountName(String subAccountName) {
            this.putQueryParameter("SubAccountName", subAccountName);
            this.subAccountName = subAccountName;
            return this;
        }

        /**
         * <p>The cloud asset vendor. Valid values:</p>
         * <ul>
         * <li><strong>Tencent</strong>: Tencent Cloud.</li>
         * <li><strong>HUAWEICLOUD</strong>: Huawei Cloud.</li>
         * <li><strong>Azure</strong>: Azure.</li>
         * <li><strong>AWS</strong>: AWS.</li>
         * <li><strong>VOLCENGINE</strong>: Volcengine.</li>
         * <li><strong>google</strong>: Google Cloud.</li>
         * <li><strong>CHAITIN</strong>: Chaitin Tech.</li>
         * <li><strong>FORTINET</strong>: Fortinet.</li>
         * <li><strong>THREATBOOK</strong>: ThreatBook.</li>
         * <li><strong>KingsoftCloud</strong>: Kingsoft Cloud.</li>
         * <li><strong>UCloud</strong>: UCloud.</li>
         * <li><strong>BaiduCloud</strong>: Baidu AI Cloud.</li>
         * <li><strong>WIZ</strong>: Wiz.</li>
         * <li><strong>OracleCloud</strong>: Oracle Cloud.</li>
         * <li><strong>StateCloud</strong>: e-Surfing Cloud.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>VOLCENGINE</p>
         */
        public Builder vendor(String vendor) {
            this.putQueryParameter("Vendor", vendor);
            this.vendor = vendor;
            return this;
        }

        /**
         * <p>The name of the AK account.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        public Builder vendorAuthAlias(String vendorAuthAlias) {
            this.putQueryParameter("VendorAuthAlias", vendorAuthAlias);
            this.vendorAuthAlias = vendorAuthAlias;
            return this;
        }

        @Override
        public DescribeCloudVendorAccountAKListRequest build() {
            return new DescribeCloudVendorAccountAKListRequest(this);
        } 

    } 

}
