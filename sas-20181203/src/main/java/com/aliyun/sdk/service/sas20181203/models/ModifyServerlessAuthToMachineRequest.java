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
 * {@link ModifyServerlessAuthToMachineRequest} extends {@link RequestModel}
 *
 * <p>ModifyServerlessAuthToMachineRequest</p>
 */
public class ModifyServerlessAuthToMachineRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AppCriteria")
    private String appCriteria;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AuthItem")
    private String authItem;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AutoBind")
    private Integer autoBind;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AutoOpenServerless")
    private Boolean autoOpenServerless;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BindAll")
    private Boolean bindAll;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BindAppList")
    private java.util.List<String> bindAppList;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BindAssetType")
    private String bindAssetType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BindTemplateIdList")
    private java.util.List<String> bindTemplateIdList;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BindUuidList")
    private java.util.List<String> bindUuidList;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    @com.aliyun.core.annotation.Validation(maxLength = 64)
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Criteria")
    private String criteria;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DryRun")
    private Boolean dryRun;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LogicalExp")
    private String logicalExp;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NtmVersion")
    private String ntmVersion;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PreBind")
    private Integer preBind;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PreBindOrderId")
    private Long preBindOrderId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryUid")
    private Long resourceDirectoryUid;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UnBindAppList")
    private java.util.List<String> unBindAppList;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UnBindTemplateIdList")
    private java.util.List<String> unBindTemplateIdList;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UnBindUuidList")
    private java.util.List<String> unBindUuidList;

    private ModifyServerlessAuthToMachineRequest(Builder builder) {
        super(builder);
        this.appCriteria = builder.appCriteria;
        this.authItem = builder.authItem;
        this.autoBind = builder.autoBind;
        this.autoOpenServerless = builder.autoOpenServerless;
        this.bindAll = builder.bindAll;
        this.bindAppList = builder.bindAppList;
        this.bindAssetType = builder.bindAssetType;
        this.bindTemplateIdList = builder.bindTemplateIdList;
        this.bindUuidList = builder.bindUuidList;
        this.clientToken = builder.clientToken;
        this.criteria = builder.criteria;
        this.dryRun = builder.dryRun;
        this.logicalExp = builder.logicalExp;
        this.ntmVersion = builder.ntmVersion;
        this.preBind = builder.preBind;
        this.preBindOrderId = builder.preBindOrderId;
        this.resourceDirectoryUid = builder.resourceDirectoryUid;
        this.unBindAppList = builder.unBindAppList;
        this.unBindTemplateIdList = builder.unBindTemplateIdList;
        this.unBindUuidList = builder.unBindUuidList;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifyServerlessAuthToMachineRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return appCriteria
     */
    public String getAppCriteria() {
        return this.appCriteria;
    }

    /**
     * @return authItem
     */
    public String getAuthItem() {
        return this.authItem;
    }

    /**
     * @return autoBind
     */
    public Integer getAutoBind() {
        return this.autoBind;
    }

    /**
     * @return autoOpenServerless
     */
    public Boolean getAutoOpenServerless() {
        return this.autoOpenServerless;
    }

    /**
     * @return bindAll
     */
    public Boolean getBindAll() {
        return this.bindAll;
    }

    /**
     * @return bindAppList
     */
    public java.util.List<String> getBindAppList() {
        return this.bindAppList;
    }

    /**
     * @return bindAssetType
     */
    public String getBindAssetType() {
        return this.bindAssetType;
    }

    /**
     * @return bindTemplateIdList
     */
    public java.util.List<String> getBindTemplateIdList() {
        return this.bindTemplateIdList;
    }

    /**
     * @return bindUuidList
     */
    public java.util.List<String> getBindUuidList() {
        return this.bindUuidList;
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    /**
     * @return criteria
     */
    public String getCriteria() {
        return this.criteria;
    }

    /**
     * @return dryRun
     */
    public Boolean getDryRun() {
        return this.dryRun;
    }

    /**
     * @return logicalExp
     */
    public String getLogicalExp() {
        return this.logicalExp;
    }

    /**
     * @return ntmVersion
     */
    public String getNtmVersion() {
        return this.ntmVersion;
    }

    /**
     * @return preBind
     */
    public Integer getPreBind() {
        return this.preBind;
    }

    /**
     * @return preBindOrderId
     */
    public Long getPreBindOrderId() {
        return this.preBindOrderId;
    }

    /**
     * @return resourceDirectoryUid
     */
    public Long getResourceDirectoryUid() {
        return this.resourceDirectoryUid;
    }

    /**
     * @return unBindAppList
     */
    public java.util.List<String> getUnBindAppList() {
        return this.unBindAppList;
    }

    /**
     * @return unBindTemplateIdList
     */
    public java.util.List<String> getUnBindTemplateIdList() {
        return this.unBindTemplateIdList;
    }

    /**
     * @return unBindUuidList
     */
    public java.util.List<String> getUnBindUuidList() {
        return this.unBindUuidList;
    }

    public static final class Builder extends Request.Builder<ModifyServerlessAuthToMachineRequest, Builder> {
        private String appCriteria; 
        private String authItem; 
        private Integer autoBind; 
        private Boolean autoOpenServerless; 
        private Boolean bindAll; 
        private java.util.List<String> bindAppList; 
        private String bindAssetType; 
        private java.util.List<String> bindTemplateIdList; 
        private java.util.List<String> bindUuidList; 
        private String clientToken; 
        private String criteria; 
        private Boolean dryRun; 
        private String logicalExp; 
        private String ntmVersion; 
        private Integer preBind; 
        private Long preBindOrderId; 
        private Long resourceDirectoryUid; 
        private java.util.List<String> unBindAppList; 
        private java.util.List<String> unBindTemplateIdList; 
        private java.util.List<String> unBindUuidList; 

        private Builder() {
            super();
        } 

        private Builder(ModifyServerlessAuthToMachineRequest request) {
            super(request);
            this.appCriteria = request.appCriteria;
            this.authItem = request.authItem;
            this.autoBind = request.autoBind;
            this.autoOpenServerless = request.autoOpenServerless;
            this.bindAll = request.bindAll;
            this.bindAppList = request.bindAppList;
            this.bindAssetType = request.bindAssetType;
            this.bindTemplateIdList = request.bindTemplateIdList;
            this.bindUuidList = request.bindUuidList;
            this.clientToken = request.clientToken;
            this.criteria = request.criteria;
            this.dryRun = request.dryRun;
            this.logicalExp = request.logicalExp;
            this.ntmVersion = request.ntmVersion;
            this.preBind = request.preBind;
            this.preBindOrderId = request.preBindOrderId;
            this.resourceDirectoryUid = request.resourceDirectoryUid;
            this.unBindAppList = request.unBindAppList;
            this.unBindTemplateIdList = request.unBindTemplateIdList;
            this.unBindUuidList = request.unBindUuidList;
        } 

        /**
         * <p>The query conditions for applications.</p>
         * 
         * <strong>example:</strong>
         * <p>**7ad7e3a</p>
         */
        public Builder appCriteria(String appCriteria) {
            this.putQueryParameter("AppCriteria", appCriteria);
            this.appCriteria = appCriteria;
            return this;
        }

        /**
         * <p>The instance type. Valid values:</p>
         * <ul>
         * <li><strong>SERVERLESS</strong>: Serverless asset.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>SERVERLESS</p>
         */
        public Builder authItem(String authItem) {
            this.putQueryParameter("AuthItem", authItem);
            this.authItem = authItem;
            return this;
        }

        /**
         * <p>Specifies whether to enable auto-binding. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: disabled.</li>
         * <li><strong>1</strong>: enabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder autoBind(Integer autoBind) {
            this.putQueryParameter("AutoBind", autoBind);
            this.autoBind = autoBind;
            return this;
        }

        /**
         * <p>A value of true indicates that the pay-as-you-go and Serverless modules are automatically enabled before binding. This may incur fees and requires customer confirmation. In FUNCTION mode, enabling may be triggered even if there are no pods, as long as valid function bindings exist. Other modes require valid assets to be bound. Unbinding only does not trigger enabling. If this parameter is not specified or is set to false, the original behavior is maintained. This parameter cannot be used together with PreBind=1. If ServerlessOpening is returned, retry the binding later.</p>
         */
        public Builder autoOpenServerless(Boolean autoOpenServerless) {
            this.putQueryParameter("AutoOpenServerless", autoOpenServerless);
            this.autoOpenServerless = autoOpenServerless;
            return this;
        }

        /**
         * <p>Specifies whether to bind all assets. Default value: <strong>false</strong>. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: yes.</li>
         * <li><strong>false</strong>: no.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder bindAll(Boolean bindAll) {
            this.putQueryParameter("BindAll", bindAll);
            this.bindAll = bindAll;
            return this;
        }

        /**
         * <p>The list of application IDs to bind.</p>
         * <blockquote>
         * <p>You can obtain the application IDs by calling the <a href="~~ListMachineApps~~">ListMachineApps</a> operation.</p>
         * </blockquote>
         */
        public Builder bindAppList(java.util.List<String> bindAppList) {
            this.putQueryParameter("BindAppList", bindAppList);
            this.bindAppList = bindAppList;
            return this;
        }

        /**
         * <p>The asset type to operate. Valid values:</p>
         * <ul>
         * <li><strong>INSTANCE</strong>: instance.</li>
         * <li><strong>APP</strong>: application.</li>
         * </ul>
         * <p>This parameter is required when you manage Serverless asset authorizations.</p>
         * 
         * <strong>example:</strong>
         * <p>APP</p>
         */
        public Builder bindAssetType(String bindAssetType) {
            this.putQueryParameter("BindAssetType", bindAssetType);
            this.bindAssetType = bindAssetType;
            return this;
        }

        /**
         * <p>Specifies the MicroSandbox template IDs for TEMPLATE mode or the Function Compute (FC) function IDs of the current account for FUNCTION mode. Each ID can be up to 64 characters in length. You can bind a function even if it has no running instances. Subsequent instances inherit the authorization based on the AutoBind rule.</p>
         */
        public Builder bindTemplateIdList(java.util.List<String> bindTemplateIdList) {
            this.putQueryParameter("BindTemplateIdList", bindTemplateIdList);
            this.bindTemplateIdList = bindTemplateIdList;
            return this;
        }

        /**
         * <p>The list of asset UUIDs to bind.</p>
         */
        public Builder bindUuidList(java.util.List<String> bindUuidList) {
            this.putQueryParameter("BindUuidList", bindUuidList);
            this.bindUuidList = bindUuidList;
            return this;
        }

        /**
         * <p>The client token that is used to ensure the idempotence of the request. You must use different tokens for different requests. The token can contain only ASCII characters and cannot exceed 64 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>02fb3da4-130e-11e9-8e44-0016e04115b</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>Specifies the conditions for searching assets. This parameter is in JSON format. Pay attention to the case sensitivity when entering the parameter.</p>
         * <blockquote>
         * <p>You can search for assets by using conditions such as the instance ID, instance name, VPC ID, region, and public IP address. You can call the <a href="~~DescribeCriteria~~">DescribeCriteria</a> operation to query the supported search conditions.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;name&quot;:&quot;vulStatus&quot;,&quot;value&quot;:&quot;YES&quot;,&quot;logicalExp&quot;:&quot;AND&quot;}]</p>
         */
        public Builder criteria(String criteria) {
            this.putQueryParameter("Criteria", criteria);
            this.criteria = criteria;
            return this;
        }

        /**
         * <p>Specifies whether to only precheck the request. Valid values: true: only prechecks the request and does not perform the actual operation. false: performs the actual operation.</p>
         */
        public Builder dryRun(Boolean dryRun) {
            this.putQueryParameter("DryRun", dryRun);
            this.dryRun = dryRun;
            return this;
        }

        /**
         * <p>Specifies the logical relationship among multiple search conditions. Valid values:</p>
         * <ul>
         * <li><strong>OR</strong>: indicates the logical <strong>OR</strong> relationship among multiple conditions.</li>
         * <li><strong>AND</strong>: indicates the logical <strong>AND</strong> relationship among multiple conditions.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>OR</p>
         */
        public Builder logicalExp(String logicalExp) {
            this.putQueryParameter("LogicalExp", logicalExp);
            this.logicalExp = logicalExp;
            return this;
        }

        /**
         * <p>The NTM version code for pre-binding.</p>
         * 
         * <strong>example:</strong>
         * <p>level2</p>
         */
        public Builder ntmVersion(String ntmVersion) {
            this.putQueryParameter("NtmVersion", ntmVersion);
            this.ntmVersion = ntmVersion;
            return this;
        }

        /**
         * <p>Specifies whether to perform a pre-bind operation. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: no.</li>
         * <li><strong>1</strong>: yes.</li>
         * </ul>
         * <blockquote>
         * <p>After pre-binding is enabled, the system automatically binds the corresponding version of authorizations to the specified server after the purchase is completed.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder preBind(Integer preBind) {
            this.putQueryParameter("PreBind", preBind);
            this.preBind = preBind;
            return this;
        }

        /**
         * <p>The ID of the pre-bind order.</p>
         * 
         * <strong>example:</strong>
         * <p>233016**0482</p>
         */
        public Builder preBindOrderId(Long preBindOrderId) {
            this.putQueryParameter("PreBindOrderId", preBindOrderId);
            this.preBindOrderId = preBindOrderId;
            return this;
        }

        /**
         * <p>The UID of the associated resource directory.</p>
         * 
         * <strong>example:</strong>
         * <p>123456</p>
         */
        public Builder resourceDirectoryUid(Long resourceDirectoryUid) {
            this.putQueryParameter("ResourceDirectoryUid", resourceDirectoryUid);
            this.resourceDirectoryUid = resourceDirectoryUid;
            return this;
        }

        /**
         * <p>The list of application IDs to unbind.</p>
         * <blockquote>
         * <p>You can obtain the application IDs by calling the <a href="~~ListMachineApps~~">ListMachineApps</a> operation.</p>
         * </blockquote>
         */
        public Builder unBindAppList(java.util.List<String> unBindAppList) {
            this.putQueryParameter("UnBindAppList", unBindAppList);
            this.unBindAppList = unBindAppList;
            return this;
        }

        /**
         * <p>Specifies the MicroSandbox template IDs to unbind and deactivate the corresponding continuous binding rules when BindAssetType is set to TEMPLATE. For FUNCTION mode, specifies the FC function IDs of the current customer. Each ID can be up to 64 characters in length. This unbinds the matched pods and stops subsequent authorization inheritance.</p>
         */
        public Builder unBindTemplateIdList(java.util.List<String> unBindTemplateIdList) {
            this.putQueryParameter("UnBindTemplateIdList", unBindTemplateIdList);
            this.unBindTemplateIdList = unBindTemplateIdList;
            return this;
        }

        /**
         * <p>The list of asset UUIDs to unbind.</p>
         */
        public Builder unBindUuidList(java.util.List<String> unBindUuidList) {
            this.putQueryParameter("UnBindUuidList", unBindUuidList);
            this.unBindUuidList = unBindUuidList;
            return this;
        }

        @Override
        public ModifyServerlessAuthToMachineRequest build() {
            return new ModifyServerlessAuthToMachineRequest(this);
        } 

    } 

}
