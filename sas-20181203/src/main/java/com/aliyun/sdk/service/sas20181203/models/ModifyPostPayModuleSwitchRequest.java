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
 * {@link ModifyPostPayModuleSwitchRequest} extends {@link RequestModel}
 *
 * <p>ModifyPostPayModuleSwitchRequest</p>
 */
public class ModifyPostPayModuleSwitchRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    @com.aliyun.core.annotation.Validation(maxLength = 64)
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DryRun")
    private Boolean dryRun;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EdrModuleSwitch")
    private EdrModuleSwitch edrModuleSwitch;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("FreeTrial")
    private Boolean freeTrial;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PostPaidHostAutoBind")
    private Integer postPaidHostAutoBind;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PostPaidHostAutoBindVersion")
    private Integer postPaidHostAutoBindVersion;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PostPayInstanceId")
    private String postPayInstanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PostPayModuleSwitch")
    private String postPayModuleSwitch;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PostPayModuleSwitchObj")
    private PostPayModuleSwitchObj postPayModuleSwitchObj;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    private ModifyPostPayModuleSwitchRequest(Builder builder) {
        super(builder);
        this.clientToken = builder.clientToken;
        this.dryRun = builder.dryRun;
        this.edrModuleSwitch = builder.edrModuleSwitch;
        this.freeTrial = builder.freeTrial;
        this.postPaidHostAutoBind = builder.postPaidHostAutoBind;
        this.postPaidHostAutoBindVersion = builder.postPaidHostAutoBindVersion;
        this.postPayInstanceId = builder.postPayInstanceId;
        this.postPayModuleSwitch = builder.postPayModuleSwitch;
        this.postPayModuleSwitchObj = builder.postPayModuleSwitchObj;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifyPostPayModuleSwitchRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    /**
     * @return dryRun
     */
    public Boolean getDryRun() {
        return this.dryRun;
    }

    /**
     * @return edrModuleSwitch
     */
    public EdrModuleSwitch getEdrModuleSwitch() {
        return this.edrModuleSwitch;
    }

    /**
     * @return freeTrial
     */
    public Boolean getFreeTrial() {
        return this.freeTrial;
    }

    /**
     * @return postPaidHostAutoBind
     */
    public Integer getPostPaidHostAutoBind() {
        return this.postPaidHostAutoBind;
    }

    /**
     * @return postPaidHostAutoBindVersion
     */
    public Integer getPostPaidHostAutoBindVersion() {
        return this.postPaidHostAutoBindVersion;
    }

    /**
     * @return postPayInstanceId
     */
    public String getPostPayInstanceId() {
        return this.postPayInstanceId;
    }

    /**
     * @return postPayModuleSwitch
     */
    public String getPostPayModuleSwitch() {
        return this.postPayModuleSwitch;
    }

    /**
     * @return postPayModuleSwitchObj
     */
    public PostPayModuleSwitchObj getPostPayModuleSwitchObj() {
        return this.postPayModuleSwitchObj;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public static final class Builder extends Request.Builder<ModifyPostPayModuleSwitchRequest, Builder> {
        private String clientToken; 
        private Boolean dryRun; 
        private EdrModuleSwitch edrModuleSwitch; 
        private Boolean freeTrial; 
        private Integer postPaidHostAutoBind; 
        private Integer postPaidHostAutoBindVersion; 
        private String postPayInstanceId; 
        private String postPayModuleSwitch; 
        private PostPayModuleSwitchObj postPayModuleSwitchObj; 
        private Long resourceDirectoryAccountId; 

        private Builder() {
            super();
        } 

        private Builder(ModifyPostPayModuleSwitchRequest request) {
            super(request);
            this.clientToken = request.clientToken;
            this.dryRun = request.dryRun;
            this.edrModuleSwitch = request.edrModuleSwitch;
            this.freeTrial = request.freeTrial;
            this.postPaidHostAutoBind = request.postPaidHostAutoBind;
            this.postPaidHostAutoBindVersion = request.postPaidHostAutoBindVersion;
            this.postPayInstanceId = request.postPayInstanceId;
            this.postPayModuleSwitch = request.postPayModuleSwitch;
            this.postPayModuleSwitchObj = request.postPayModuleSwitchObj;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
        } 

        /**
         * <p>The client token that is used to ensure the idempotence of the request. You can use different tokens for different requests. The token can contain only ASCII characters and cannot exceed 64 characters in length.</p>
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
         * <p>Specifies whether to only precheck the request. Valid values: true: Only prechecks the request without performing the actual operation. false: Performs the actual operation.</p>
         */
        public Builder dryRun(Boolean dryRun) {
            this.putQueryParameter("DryRun", dryRun);
            this.dryRun = dryRun;
            return this;
        }

        /**
         * <p>The switch configuration for the EDR module.</p>
         */
        public Builder edrModuleSwitch(EdrModuleSwitch edrModuleSwitch) {
            String edrModuleSwitchShrink = shrink(edrModuleSwitch, "EdrModuleSwitch", "json");
            this.putQueryParameter("EdrModuleSwitch", edrModuleSwitchShrink);
            this.edrModuleSwitch = edrModuleSwitch;
            return this;
        }

        /**
         * <p>Specifies whether to use the free trial. Default value: false. This parameter cannot be modified.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder freeTrial(Boolean freeTrial) {
            this.putQueryParameter("FreeTrial", freeTrial);
            this.freeTrial = freeTrial;
            return this;
        }

        /**
         * <p>Specifies whether to automatically bind new assets to host and container protection. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: Disabled.</li>
         * <li><strong>1</strong>: Enabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder postPaidHostAutoBind(Integer postPaidHostAutoBind) {
            this.putQueryParameter("PostPaidHostAutoBind", postPaidHostAutoBind);
            this.postPaidHostAutoBind = postPaidHostAutoBind;
            return this;
        }

        /**
         * <p>The edition to which new assets are automatically bound for host and container protection. Valid values:</p>
         * <ul>
         * <li><strong>1</strong>: Free Edition </li>
         * <li><strong>3</strong>: Enterprise Edition</li>
         * <li><strong>5</strong>: Premium Edition</li>
         * <li><strong>6</strong>: Anti-virus Edition    </li>
         * <li><strong>7</strong>: Ultimate Edition</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        public Builder postPaidHostAutoBindVersion(Integer postPaidHostAutoBindVersion) {
            this.putQueryParameter("PostPaidHostAutoBindVersion", postPaidHostAutoBindVersion);
            this.postPaidHostAutoBindVersion = postPaidHostAutoBindVersion;
            return this;
        }

        /**
         * <p>The pay-as-you-go instance ID. This parameter is required.</p>
         * <blockquote>
         * <p>Invoke the <a href="~~DescribeVersionConfig~~">DescribeVersionConfig</a> operation to obtain this parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>postpay-sas-**</p>
         */
        public Builder postPayInstanceId(String postPayInstanceId) {
            this.putQueryParameter("PostPayInstanceId", postPayInstanceId);
            this.postPayInstanceId = postPayInstanceId;
            return this;
        }

        /**
         * <p>The switch status of pay-as-you-go modules. The value is a JSON string. Valid values:</p>
         * <ul>
         * <li>Key:<ul>
         * <li><strong>VUL</strong>: Vulnerability fixing module</li>
         * <li><strong>CSPM</strong>: Cloud Security Posture Management (CSPM) module</li>
         * <li><strong>AGENTLESS</strong>: Agentless detection module</li>
         * <li><strong>SERVERLESS</strong>: Serverless security module</li>
         * <li><strong>CTDR</strong>: Cloud Threat Detection and Response (CTDR) module</li>
         * <li><strong>POST_HOST</strong>: Host and container security module</li>
         * <li><strong>SDK</strong>: Malicious file detection SDK module</li>
         * <li><strong>RASP</strong>: Application protection module</li>
         * <li><strong>CTDR_STORAGE</strong>: Log management module</li>
         * <li><strong>ANTI_RANSOMWARE</strong>: Anti-ransomware management</li>
         * </ul>
         * </li>
         * <li>Value: 0: Disabled. 1: Enabled.</li>
         * </ul>
         * <blockquote>
         * <p>The values of modules that are not specified remain unchanged.</p>
         * </blockquote>
         * <p><notice>This parameter has the same meaning as PostPayModuleSwitchObj. If both parameters are specified, the value of PostPayModuleSwitch takes precedence.</notice></p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;VUL&quot;:1,&quot;CSPM&quot;:0}</p>
         */
        public Builder postPayModuleSwitch(String postPayModuleSwitch) {
            this.putQueryParameter("PostPayModuleSwitch", postPayModuleSwitch);
            this.postPayModuleSwitch = postPayModuleSwitch;
            return this;
        }

        /**
         * <p>The switches of pay-as-you-go modules.</p>
         * <blockquote>
         * <p>Notice: This parameter has the same meaning as PostPayModuleSwitch. If both parameters are specified, the value of PostPayModuleSwitch takes precedence.</notice></p>
         * </blockquote>
         */
        public Builder postPayModuleSwitchObj(PostPayModuleSwitchObj postPayModuleSwitchObj) {
            String postPayModuleSwitchObjShrink = shrink(postPayModuleSwitchObj, "PostPayModuleSwitchObj", "json");
            this.putQueryParameter("PostPayModuleSwitchObj", postPayModuleSwitchObjShrink);
            this.postPayModuleSwitchObj = postPayModuleSwitchObj;
            return this;
        }

        /**
         * <p>The ID of the member accounts in the resource folder. The ID is an Alibaba Cloud account ID.</p>
         * <blockquote>
         * <p>Invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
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

        @Override
        public ModifyPostPayModuleSwitchRequest build() {
            return new ModifyPostPayModuleSwitchRequest(this);
        } 

    } 

    /**
     * 
     * {@link ModifyPostPayModuleSwitchRequest} extends {@link TeaModel}
     *
     * <p>ModifyPostPayModuleSwitchRequest</p>
     */
    public static class EdrModuleSwitch extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AutoBind")
        private Integer autoBind;

        @com.aliyun.core.annotation.NameInMap("EDR_HOST_USAGE")
        private Long EDR_HOST_USAGE;

        private EdrModuleSwitch(Builder builder) {
            this.autoBind = builder.autoBind;
            this.EDR_HOST_USAGE = builder.EDR_HOST_USAGE;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static EdrModuleSwitch create() {
            return builder().build();
        }

        /**
         * @return autoBind
         */
        public Integer getAutoBind() {
            return this.autoBind;
        }

        /**
         * @return EDR_HOST_USAGE
         */
        public Long getEDR_HOST_USAGE() {
            return this.EDR_HOST_USAGE;
        }

        public static final class Builder {
            private Integer autoBind; 
            private Long EDR_HOST_USAGE; 

            private Builder() {
            } 

            private Builder(EdrModuleSwitch model) {
                this.autoBind = model.autoBind;
                this.EDR_HOST_USAGE = model.EDR_HOST_USAGE;
            } 

            /**
             * <p>Specifies whether to enable automatic binding of new assets to EDR. Valid values: 0: Disabled. 1: Enabled.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder autoBind(Integer autoBind) {
                this.autoBind = autoBind;
                return this;
            }

            /**
             * <p>The authorized quota for EDR hosts.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder EDR_HOST_USAGE(Long EDR_HOST_USAGE) {
                this.EDR_HOST_USAGE = EDR_HOST_USAGE;
                return this;
            }

            public EdrModuleSwitch build() {
                return new EdrModuleSwitch(this);
            } 

        } 

    }
    /**
     * 
     * {@link ModifyPostPayModuleSwitchRequest} extends {@link TeaModel}
     *
     * <p>ModifyPostPayModuleSwitchRequest</p>
     */
    public static class PostPayModuleSwitchObj extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Agentless")
        private Integer agentless;

        @com.aliyun.core.annotation.NameInMap("AiDigital")
        private Integer aiDigital;

        @com.aliyun.core.annotation.NameInMap("AntiRansomware")
        private Integer antiRansomware;

        @com.aliyun.core.annotation.NameInMap("BasicService")
        private Integer basicService;

        @com.aliyun.core.annotation.NameInMap("Cspm")
        private Integer cspm;

        @com.aliyun.core.annotation.NameInMap("CspmInstance")
        private Integer cspmInstance;

        @com.aliyun.core.annotation.NameInMap("Ctdr")
        private Integer ctdr;

        @com.aliyun.core.annotation.NameInMap("CtdrStorage")
        private Integer ctdrStorage;

        @com.aliyun.core.annotation.NameInMap("ImageScan")
        private Integer imageScan;

        @com.aliyun.core.annotation.NameInMap("PostHost")
        private Integer postHost;

        @com.aliyun.core.annotation.NameInMap("Rasp")
        private Integer rasp;

        @com.aliyun.core.annotation.NameInMap("Sdk")
        private Integer sdk;

        @com.aliyun.core.annotation.NameInMap("Serverless")
        private Integer serverless;

        @com.aliyun.core.annotation.NameInMap("Vul")
        private Integer vul;

        @com.aliyun.core.annotation.NameInMap("WebLock")
        private Integer webLock;

        private PostPayModuleSwitchObj(Builder builder) {
            this.agentless = builder.agentless;
            this.aiDigital = builder.aiDigital;
            this.antiRansomware = builder.antiRansomware;
            this.basicService = builder.basicService;
            this.cspm = builder.cspm;
            this.cspmInstance = builder.cspmInstance;
            this.ctdr = builder.ctdr;
            this.ctdrStorage = builder.ctdrStorage;
            this.imageScan = builder.imageScan;
            this.postHost = builder.postHost;
            this.rasp = builder.rasp;
            this.sdk = builder.sdk;
            this.serverless = builder.serverless;
            this.vul = builder.vul;
            this.webLock = builder.webLock;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PostPayModuleSwitchObj create() {
            return builder().build();
        }

        /**
         * @return agentless
         */
        public Integer getAgentless() {
            return this.agentless;
        }

        /**
         * @return aiDigital
         */
        public Integer getAiDigital() {
            return this.aiDigital;
        }

        /**
         * @return antiRansomware
         */
        public Integer getAntiRansomware() {
            return this.antiRansomware;
        }

        /**
         * @return basicService
         */
        public Integer getBasicService() {
            return this.basicService;
        }

        /**
         * @return cspm
         */
        public Integer getCspm() {
            return this.cspm;
        }

        /**
         * @return cspmInstance
         */
        public Integer getCspmInstance() {
            return this.cspmInstance;
        }

        /**
         * @return ctdr
         */
        public Integer getCtdr() {
            return this.ctdr;
        }

        /**
         * @return ctdrStorage
         */
        public Integer getCtdrStorage() {
            return this.ctdrStorage;
        }

        /**
         * @return imageScan
         */
        public Integer getImageScan() {
            return this.imageScan;
        }

        /**
         * @return postHost
         */
        public Integer getPostHost() {
            return this.postHost;
        }

        /**
         * @return rasp
         */
        public Integer getRasp() {
            return this.rasp;
        }

        /**
         * @return sdk
         */
        public Integer getSdk() {
            return this.sdk;
        }

        /**
         * @return serverless
         */
        public Integer getServerless() {
            return this.serverless;
        }

        /**
         * @return vul
         */
        public Integer getVul() {
            return this.vul;
        }

        /**
         * @return webLock
         */
        public Integer getWebLock() {
            return this.webLock;
        }

        public static final class Builder {
            private Integer agentless; 
            private Integer aiDigital; 
            private Integer antiRansomware; 
            private Integer basicService; 
            private Integer cspm; 
            private Integer cspmInstance; 
            private Integer ctdr; 
            private Integer ctdrStorage; 
            private Integer imageScan; 
            private Integer postHost; 
            private Integer rasp; 
            private Integer sdk; 
            private Integer serverless; 
            private Integer vul; 
            private Integer webLock; 

            private Builder() {
            } 

            private Builder(PostPayModuleSwitchObj model) {
                this.agentless = model.agentless;
                this.aiDigital = model.aiDigital;
                this.antiRansomware = model.antiRansomware;
                this.basicService = model.basicService;
                this.cspm = model.cspm;
                this.cspmInstance = model.cspmInstance;
                this.ctdr = model.ctdr;
                this.ctdrStorage = model.ctdrStorage;
                this.imageScan = model.imageScan;
                this.postHost = model.postHost;
                this.rasp = model.rasp;
                this.sdk = model.sdk;
                this.serverless = model.serverless;
                this.vul = model.vul;
                this.webLock = model.webLock;
            } 

            /**
             * <p>The agentless detection module. Valid values:</p>
             * <ul>
             * <li><strong>0</strong>: Disabled.</li>
             * <li><strong>1</strong>: Enabled.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder agentless(Integer agentless) {
                this.agentless = agentless;
                return this;
            }

            /**
             * <p>The AI digital human module.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder aiDigital(Integer aiDigital) {
                this.aiDigital = aiDigital;
                return this;
            }

            /**
             * <p>The anti-ransomware module. Valid values:</p>
             * <ul>
             * <li><strong>0</strong>: Disabled.</li>
             * <li><strong>1</strong>: Enabled.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder antiRansomware(Integer antiRansomware) {
                this.antiRansomware = antiRansomware;
                return this;
            }

            /**
             * <p>The basic service module. Valid values:</p>
             * <ul>
             * <li><strong>0</strong>: Disabled.</li>
             * <li><strong>1</strong>: Enabled.</li>
             * </ul>
             * <blockquote>
             * <p>Notice: The switch for the basic service module cannot be manually modified. The module is enabled when other modules are enabled, and the module is disabled when all other modules are disabled.</notice></p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder basicService(Integer basicService) {
                this.basicService = basicService;
                return this;
            }

            /**
             * <p>The cloud security configuration check module. Valid values:</p>
             * <ul>
             * <li><strong>0</strong>: Disabled.</li>
             * <li><strong>1</strong>: Enabled.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder cspm(Integer cspm) {
                this.cspm = cspm;
                return this;
            }

            /**
             * <p>The Agentic cloud security configuration check module. Valid values:</p>
             * <ul>
             * <li><strong>0</strong>: Disabled.</li>
             * <li><strong>1</strong>: Enabled.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder cspmInstance(Integer cspmInstance) {
                this.cspmInstance = cspmInstance;
                return this;
            }

            /**
             * <p>The Cloud Threat Detection and Response (CTDR) module. Valid values:</p>
             * <ul>
             * <li><strong>0</strong>: Disabled.</li>
             * <li><strong>1</strong>: Enabled.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder ctdr(Integer ctdr) {
                this.ctdr = ctdr;
                return this;
            }

            /**
             * <p>The log management module. Valid values:</p>
             * <ul>
             * <li><strong>0</strong>: Disabled.</li>
             * <li><strong>1</strong>: Enabled.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder ctdrStorage(Integer ctdrStorage) {
                this.ctdrStorage = ctdrStorage;
                return this;
            }

            /**
             * <p>The image scan module. Valid values:</p>
             * <ul>
             * <li><strong>0</strong>: Disabled.</li>
             * <li><strong>1</strong>: Enabled.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder imageScan(Integer imageScan) {
                this.imageScan = imageScan;
                return this;
            }

            /**
             * <p>The host and container security module. Valid values:</p>
             * <ul>
             * <li><strong>0</strong>: Disabled.</li>
             * <li><strong>1</strong>: Enabled.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder postHost(Integer postHost) {
                this.postHost = postHost;
                return this;
            }

            /**
             * <p>The application protection module. Valid values:</p>
             * <ul>
             * <li><strong>0</strong>: Disabled.</li>
             * <li><strong>1</strong>: Enabled.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder rasp(Integer rasp) {
                this.rasp = rasp;
                return this;
            }

            /**
             * <p>The malicious file detection SDK module. Valid values:</p>
             * <ul>
             * <li><strong>0</strong>: Disabled.</li>
             * <li><strong>1</strong>: Enabled.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder sdk(Integer sdk) {
                this.sdk = sdk;
                return this;
            }

            /**
             * <p>The Serverless security module. Valid values:</p>
             * <ul>
             * <li><strong>0</strong>: Disabled.</li>
             * <li><strong>1</strong>: Enabled.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder serverless(Integer serverless) {
                this.serverless = serverless;
                return this;
            }

            /**
             * <p>The vulnerability fixing module. Valid values:</p>
             * <ul>
             * <li><strong>0</strong>: Disabled.</li>
             * <li><strong>1</strong>: Enabled.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder vul(Integer vul) {
                this.vul = vul;
                return this;
            }

            /**
             * <p>The file tamper-proofing module. Valid values:</p>
             * <ul>
             * <li><strong>0</strong>: Disabled.</li>
             * <li><strong>1</strong>: Enabled.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder webLock(Integer webLock) {
                this.webLock = webLock;
                return this;
            }

            public PostPayModuleSwitchObj build() {
                return new PostPayModuleSwitchObj(this);
            } 

        } 

    }
}
