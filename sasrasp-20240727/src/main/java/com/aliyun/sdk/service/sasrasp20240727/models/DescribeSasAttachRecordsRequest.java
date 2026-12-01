// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sasrasp20240727.models;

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
 * {@link DescribeSasAttachRecordsRequest} extends {@link RequestModel}
 *
 * <p>DescribeSasAttachRecordsRequest</p>
 */
public class DescribeSasAttachRecordsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ApplicationId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String applicationId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AttachRegionId")
    private String attachRegionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AttachState")
    private Long attachState;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AttachSwitch")
    private String attachSwitch;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EcsUuID")
    private String ecsUuID;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("HostIdList")
    private java.util.List<String> hostIdList;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstallState")
    private String installState;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceName")
    private String instanceName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InternetIp")
    private String internetIp;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IntranetIp")
    private String intranetIp;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageNumber")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long pageNumber;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SaeAppId")
    private String saeAppId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("VendorName")
    private String vendorName;

    private DescribeSasAttachRecordsRequest(Builder builder) {
        super(builder);
        this.applicationId = builder.applicationId;
        this.attachRegionId = builder.attachRegionId;
        this.attachState = builder.attachState;
        this.attachSwitch = builder.attachSwitch;
        this.ecsUuID = builder.ecsUuID;
        this.hostIdList = builder.hostIdList;
        this.installState = builder.installState;
        this.instanceName = builder.instanceName;
        this.internetIp = builder.internetIp;
        this.intranetIp = builder.intranetIp;
        this.lang = builder.lang;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.saeAppId = builder.saeAppId;
        this.vendorName = builder.vendorName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeSasAttachRecordsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return applicationId
     */
    public String getApplicationId() {
        return this.applicationId;
    }

    /**
     * @return attachRegionId
     */
    public String getAttachRegionId() {
        return this.attachRegionId;
    }

    /**
     * @return attachState
     */
    public Long getAttachState() {
        return this.attachState;
    }

    /**
     * @return attachSwitch
     */
    public String getAttachSwitch() {
        return this.attachSwitch;
    }

    /**
     * @return ecsUuID
     */
    public String getEcsUuID() {
        return this.ecsUuID;
    }

    /**
     * @return hostIdList
     */
    public java.util.List<String> getHostIdList() {
        return this.hostIdList;
    }

    /**
     * @return installState
     */
    public String getInstallState() {
        return this.installState;
    }

    /**
     * @return instanceName
     */
    public String getInstanceName() {
        return this.instanceName;
    }

    /**
     * @return internetIp
     */
    public String getInternetIp() {
        return this.internetIp;
    }

    /**
     * @return intranetIp
     */
    public String getIntranetIp() {
        return this.intranetIp;
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    /**
     * @return pageNumber
     */
    public Long getPageNumber() {
        return this.pageNumber;
    }

    /**
     * @return pageSize
     */
    public Long getPageSize() {
        return this.pageSize;
    }

    /**
     * @return saeAppId
     */
    public String getSaeAppId() {
        return this.saeAppId;
    }

    /**
     * @return vendorName
     */
    public String getVendorName() {
        return this.vendorName;
    }

    public static final class Builder extends Request.Builder<DescribeSasAttachRecordsRequest, Builder> {
        private String applicationId; 
        private String attachRegionId; 
        private Long attachState; 
        private String attachSwitch; 
        private String ecsUuID; 
        private java.util.List<String> hostIdList; 
        private String installState; 
        private String instanceName; 
        private String internetIp; 
        private String intranetIp; 
        private String lang; 
        private Long pageNumber; 
        private Long pageSize; 
        private String saeAppId; 
        private String vendorName; 

        private Builder() {
            super();
        } 

        private Builder(DescribeSasAttachRecordsRequest request) {
            super(request);
            this.applicationId = request.applicationId;
            this.attachRegionId = request.attachRegionId;
            this.attachState = request.attachState;
            this.attachSwitch = request.attachSwitch;
            this.ecsUuID = request.ecsUuID;
            this.hostIdList = request.hostIdList;
            this.installState = request.installState;
            this.instanceName = request.instanceName;
            this.internetIp = request.internetIp;
            this.intranetIp = request.intranetIp;
            this.lang = request.lang;
            this.pageNumber = request.pageNumber;
            this.pageSize = request.pageSize;
            this.saeAppId = request.saeAppId;
            this.vendorName = request.vendorName;
        } 

        /**
         * <p>The application ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>67e280fb866f097cf07d****</p>
         */
        public Builder applicationId(String applicationId) {
            this.putQueryParameter("ApplicationId", applicationId);
            this.applicationId = applicationId;
            return this;
        }

        /**
         * <p>The region ID of the onboarded asset.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder attachRegionId(String attachRegionId) {
            this.putQueryParameter("AttachRegionId", attachRegionId);
            this.attachRegionId = attachRegionId;
            return this;
        }

        /**
         * <p>The accessed state of the RASP probe. Valid values:</p>
         * <ul>
         * <li>0: All onboarded.</li>
         * <li>1: Partially onboarded.</li>
         * <li>2: Onboarding failed.</li>
         * <li>3: Onboarding.</li>
         * <li>4: Not onboarded.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder attachState(Long attachState) {
            this.putQueryParameter("AttachState", attachState);
            this.attachState = attachState;
            return this;
        }

        /**
         * <p>The RASP probe onboarding switch. Valid values:</p>
         * <ul>
         * <li>ON: Enabled.</li>
         * <li>OFF: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ON</p>
         */
        public Builder attachSwitch(String attachSwitch) {
            this.putQueryParameter("AttachSwitch", attachSwitch);
            this.attachSwitch = attachSwitch;
            return this;
        }

        /**
         * <p>The UUID of the ECS asset in Security Center. If both EcsUuID and HostIdList are specified, only records that meet both conditions are returned.</p>
         * 
         * <strong>example:</strong>
         * <p>00000000-0000-4000-8000-000000000001</p>
         */
        public Builder ecsUuID(String ecsUuID) {
            this.putQueryParameter("EcsUuID", ecsUuID);
            this.ecsUuID = ecsUuID;
            return this;
        }

        /**
         * <p>The host ID list. If both EcsUuID and HostIdList are specified, only records that meet both conditions are returned.</p>
         */
        public Builder hostIdList(java.util.List<String> hostIdList) {
            this.putQueryParameter("HostIdList", hostIdList);
            this.hostIdList = hostIdList;
            return this;
        }

        /**
         * <p>The RASP probe installation status. The value is a numeric string and has the same meaning as the response parameter InstallState. Valid values:</p>
         * <ul>
         * <li>0: Installed.</li>
         * <li>1: Installing.</li>
         * <li>2: Installation failed.</li>
         * <li>3: Installation timed out.</li>
         * <li>4: Uninstalled.</li>
         * <li>5: Uninstalling.</li>
         * <li>6: Uninstallation failed.</li>
         * <li>7: Uninstallation timed out.</li>
         * </ul>
         * <p>The list and count of host onboarding records are filtered based on this parameter. The list of SAE onboarding records is not filtered based on this parameter. If SaeAppId is specified, the SAE count is filtered based on this parameter. If SaeAppId is not specified, neither the merged SAE list nor the count is filtered based on this parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder installState(String installState) {
            this.putQueryParameter("InstallState", installState);
            this.installState = installState;
            return this;
        }

        /**
         * <p>The instance name.</p>
         * 
         * <strong>example:</strong>
         * <p>Name</p>
         */
        public Builder instanceName(String instanceName) {
            this.putQueryParameter("InstanceName", instanceName);
            this.instanceName = instanceName;
            return this;
        }

        /**
         * <p>The public IP address.</p>
         * 
         * <strong>example:</strong>
         * <p>152.6.52.1</p>
         */
        public Builder internetIp(String internetIp) {
            this.putQueryParameter("InternetIp", internetIp);
            this.internetIp = internetIp;
            return this;
        }

        /**
         * <p>The private IP address.</p>
         * 
         * <strong>example:</strong>
         * <p>127.0.0.1</p>
         */
        public Builder intranetIp(String intranetIp) {
            this.putQueryParameter("IntranetIp", intranetIp);
            this.intranetIp = intranetIp;
            return this;
        }

        /**
         * <p>The compatibility parameter. This parameter does not affect the response.</p>
         * 
         * <strong>example:</strong>
         * <p>zh</p>
         */
        public Builder lang(String lang) {
            this.putBodyParameter("Lang", lang);
            this.lang = lang;
            return this;
        }

        /**
         * <p>The page number. Pages start from 1.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Long pageNumber) {
            this.putQueryParameter("PageNumber", pageNumber);
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The number of entries to return on each page. Valid values: 1 to 100.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder pageSize(Long pageSize) {
            this.putQueryParameter("PageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The ID of the Serverless App Engine (SAE) application under the current account. The application is not required to belong to the application group specified by ApplicationId.</p>
         * 
         * <strong>example:</strong>
         * <p>7171a6ca-d1cd-4928-8642-7d5cfe69****</p>
         */
        public Builder saeAppId(String saeAppId) {
            this.putQueryParameter("SaeAppId", saeAppId);
            this.saeAppId = saeAppId;
            return this;
        }

        /**
         * <p>The name of the vendor to which the asset belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>ALIYUN</p>
         */
        public Builder vendorName(String vendorName) {
            this.putQueryParameter("VendorName", vendorName);
            this.vendorName = vendorName;
            return this;
        }

        @Override
        public DescribeSasAttachRecordsRequest build() {
            return new DescribeSasAttachRecordsRequest(this);
        } 

    } 

}
