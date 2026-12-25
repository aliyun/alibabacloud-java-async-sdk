// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.csas20230120.models;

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
 * {@link TypedAIAsset} extends {@link TeaModel}
 *
 * <p>TypedAIAsset</p>
 */
public class TypedAIAsset extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AccessType")
    private String accessType;

    @com.aliyun.core.annotation.NameInMap("AgentId")
    private String agentId;

    @com.aliyun.core.annotation.NameInMap("ConfigPath")
    private String configPath;

    @com.aliyun.core.annotation.NameInMap("Description")
    private String description;

    @com.aliyun.core.annotation.NameInMap("Endpoint")
    private String endpoint;

    @com.aliyun.core.annotation.NameInMap("EndpointType")
    private String endpointType;

    @com.aliyun.core.annotation.NameInMap("FirstSeen")
    private String firstSeen;

    @com.aliyun.core.annotation.NameInMap("Form")
    private String form;

    @com.aliyun.core.annotation.NameInMap("Id")
    private String id;

    @com.aliyun.core.annotation.NameInMap("IdentityIdentifiers")
    private IdentityIdentifiers identityIdentifiers;

    @com.aliyun.core.annotation.NameInMap("InstallPath")
    private String installPath;

    @com.aliyun.core.annotation.NameInMap("InstanceLocalId")
    private String instanceLocalId;

    @com.aliyun.core.annotation.NameInMap("LastCheckTime")
    private String lastCheckTime;

    @com.aliyun.core.annotation.NameInMap("LastDetectTaskId")
    private String lastDetectTaskId;

    @com.aliyun.core.annotation.NameInMap("LastSeen")
    private String lastSeen;

    @com.aliyun.core.annotation.NameInMap("MatchedRules")
    private java.util.List<String> matchedRules;

    @com.aliyun.core.annotation.NameInMap("McpId")
    private String mcpId;

    @com.aliyun.core.annotation.NameInMap("ProductCode")
    private String productCode;

    @com.aliyun.core.annotation.NameInMap("ProviderId")
    private String providerId;

    @com.aliyun.core.annotation.NameInMap("ProviderName")
    private String providerName;

    @com.aliyun.core.annotation.NameInMap("ProviderNameCn")
    private String providerNameCn;

    @com.aliyun.core.annotation.NameInMap("ProviderNameEn")
    private String providerNameEn;

    @com.aliyun.core.annotation.NameInMap("ProviderType")
    private String providerType;

    @com.aliyun.core.annotation.NameInMap("RecognitionEvidence")
    private RecognitionEvidence recognitionEvidence;

    @com.aliyun.core.annotation.NameInMap("RecognitionStatus")
    private String recognitionStatus;

    @com.aliyun.core.annotation.NameInMap("RiskInfo")
    private RiskInfo riskInfo;

    @com.aliyun.core.annotation.NameInMap("RiskLevel")
    private String riskLevel;

    @com.aliyun.core.annotation.NameInMap("ScanId")
    private String scanId;

    @com.aliyun.core.annotation.NameInMap("SourceType")
    private String sourceType;

    @com.aliyun.core.annotation.NameInMap("StandardSha256")
    private String standardSha256;

    @com.aliyun.core.annotation.NameInMap("Transport")
    private String transport;

    @com.aliyun.core.annotation.NameInMap("Vendor")
    private Integer vendor;

    @com.aliyun.core.annotation.NameInMap("Version")
    private String version;

    private TypedAIAsset(Builder builder) {
        this.accessType = builder.accessType;
        this.agentId = builder.agentId;
        this.configPath = builder.configPath;
        this.description = builder.description;
        this.endpoint = builder.endpoint;
        this.endpointType = builder.endpointType;
        this.firstSeen = builder.firstSeen;
        this.form = builder.form;
        this.id = builder.id;
        this.identityIdentifiers = builder.identityIdentifiers;
        this.installPath = builder.installPath;
        this.instanceLocalId = builder.instanceLocalId;
        this.lastCheckTime = builder.lastCheckTime;
        this.lastDetectTaskId = builder.lastDetectTaskId;
        this.lastSeen = builder.lastSeen;
        this.matchedRules = builder.matchedRules;
        this.mcpId = builder.mcpId;
        this.productCode = builder.productCode;
        this.providerId = builder.providerId;
        this.providerName = builder.providerName;
        this.providerNameCn = builder.providerNameCn;
        this.providerNameEn = builder.providerNameEn;
        this.providerType = builder.providerType;
        this.recognitionEvidence = builder.recognitionEvidence;
        this.recognitionStatus = builder.recognitionStatus;
        this.riskInfo = builder.riskInfo;
        this.riskLevel = builder.riskLevel;
        this.scanId = builder.scanId;
        this.sourceType = builder.sourceType;
        this.standardSha256 = builder.standardSha256;
        this.transport = builder.transport;
        this.vendor = builder.vendor;
        this.version = builder.version;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static TypedAIAsset create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return accessType
     */
    public String getAccessType() {
        return this.accessType;
    }

    /**
     * @return agentId
     */
    public String getAgentId() {
        return this.agentId;
    }

    /**
     * @return configPath
     */
    public String getConfigPath() {
        return this.configPath;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return endpoint
     */
    public String getEndpoint() {
        return this.endpoint;
    }

    /**
     * @return endpointType
     */
    public String getEndpointType() {
        return this.endpointType;
    }

    /**
     * @return firstSeen
     */
    public String getFirstSeen() {
        return this.firstSeen;
    }

    /**
     * @return form
     */
    public String getForm() {
        return this.form;
    }

    /**
     * @return id
     */
    public String getId() {
        return this.id;
    }

    /**
     * @return identityIdentifiers
     */
    public IdentityIdentifiers getIdentityIdentifiers() {
        return this.identityIdentifiers;
    }

    /**
     * @return installPath
     */
    public String getInstallPath() {
        return this.installPath;
    }

    /**
     * @return instanceLocalId
     */
    public String getInstanceLocalId() {
        return this.instanceLocalId;
    }

    /**
     * @return lastCheckTime
     */
    public String getLastCheckTime() {
        return this.lastCheckTime;
    }

    /**
     * @return lastDetectTaskId
     */
    public String getLastDetectTaskId() {
        return this.lastDetectTaskId;
    }

    /**
     * @return lastSeen
     */
    public String getLastSeen() {
        return this.lastSeen;
    }

    /**
     * @return matchedRules
     */
    public java.util.List<String> getMatchedRules() {
        return this.matchedRules;
    }

    /**
     * @return mcpId
     */
    public String getMcpId() {
        return this.mcpId;
    }

    /**
     * @return productCode
     */
    public String getProductCode() {
        return this.productCode;
    }

    /**
     * @return providerId
     */
    public String getProviderId() {
        return this.providerId;
    }

    /**
     * @return providerName
     */
    public String getProviderName() {
        return this.providerName;
    }

    /**
     * @return providerNameCn
     */
    public String getProviderNameCn() {
        return this.providerNameCn;
    }

    /**
     * @return providerNameEn
     */
    public String getProviderNameEn() {
        return this.providerNameEn;
    }

    /**
     * @return providerType
     */
    public String getProviderType() {
        return this.providerType;
    }

    /**
     * @return recognitionEvidence
     */
    public RecognitionEvidence getRecognitionEvidence() {
        return this.recognitionEvidence;
    }

    /**
     * @return recognitionStatus
     */
    public String getRecognitionStatus() {
        return this.recognitionStatus;
    }

    /**
     * @return riskInfo
     */
    public RiskInfo getRiskInfo() {
        return this.riskInfo;
    }

    /**
     * @return riskLevel
     */
    public String getRiskLevel() {
        return this.riskLevel;
    }

    /**
     * @return scanId
     */
    public String getScanId() {
        return this.scanId;
    }

    /**
     * @return sourceType
     */
    public String getSourceType() {
        return this.sourceType;
    }

    /**
     * @return standardSha256
     */
    public String getStandardSha256() {
        return this.standardSha256;
    }

    /**
     * @return transport
     */
    public String getTransport() {
        return this.transport;
    }

    /**
     * @return vendor
     */
    public Integer getVendor() {
        return this.vendor;
    }

    /**
     * @return version
     */
    public String getVersion() {
        return this.version;
    }

    public static final class Builder {
        private String accessType; 
        private String agentId; 
        private String configPath; 
        private String description; 
        private String endpoint; 
        private String endpointType; 
        private String firstSeen; 
        private String form; 
        private String id; 
        private IdentityIdentifiers identityIdentifiers; 
        private String installPath; 
        private String instanceLocalId; 
        private String lastCheckTime; 
        private String lastDetectTaskId; 
        private String lastSeen; 
        private java.util.List<String> matchedRules; 
        private String mcpId; 
        private String productCode; 
        private String providerId; 
        private String providerName; 
        private String providerNameCn; 
        private String providerNameEn; 
        private String providerType; 
        private RecognitionEvidence recognitionEvidence; 
        private String recognitionStatus; 
        private RiskInfo riskInfo; 
        private String riskLevel; 
        private String scanId; 
        private String sourceType; 
        private String standardSha256; 
        private String transport; 
        private Integer vendor; 
        private String version; 

        private Builder() {
        } 

        private Builder(TypedAIAsset model) {
            this.accessType = model.accessType;
            this.agentId = model.agentId;
            this.configPath = model.configPath;
            this.description = model.description;
            this.endpoint = model.endpoint;
            this.endpointType = model.endpointType;
            this.firstSeen = model.firstSeen;
            this.form = model.form;
            this.id = model.id;
            this.identityIdentifiers = model.identityIdentifiers;
            this.installPath = model.installPath;
            this.instanceLocalId = model.instanceLocalId;
            this.lastCheckTime = model.lastCheckTime;
            this.lastDetectTaskId = model.lastDetectTaskId;
            this.lastSeen = model.lastSeen;
            this.matchedRules = model.matchedRules;
            this.mcpId = model.mcpId;
            this.productCode = model.productCode;
            this.providerId = model.providerId;
            this.providerName = model.providerName;
            this.providerNameCn = model.providerNameCn;
            this.providerNameEn = model.providerNameEn;
            this.providerType = model.providerType;
            this.recognitionEvidence = model.recognitionEvidence;
            this.recognitionStatus = model.recognitionStatus;
            this.riskInfo = model.riskInfo;
            this.riskLevel = model.riskLevel;
            this.scanId = model.scanId;
            this.sourceType = model.sourceType;
            this.standardSha256 = model.standardSha256;
            this.transport = model.transport;
            this.vendor = model.vendor;
            this.version = model.version;
        } 

        /**
         * AccessType.
         */
        public Builder accessType(String accessType) {
            this.accessType = accessType;
            return this;
        }

        /**
         * AgentId.
         */
        public Builder agentId(String agentId) {
            this.agentId = agentId;
            return this;
        }

        /**
         * ConfigPath.
         */
        public Builder configPath(String configPath) {
            this.configPath = configPath;
            return this;
        }

        /**
         * Description.
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * Endpoint.
         */
        public Builder endpoint(String endpoint) {
            this.endpoint = endpoint;
            return this;
        }

        /**
         * EndpointType.
         */
        public Builder endpointType(String endpointType) {
            this.endpointType = endpointType;
            return this;
        }

        /**
         * FirstSeen.
         */
        public Builder firstSeen(String firstSeen) {
            this.firstSeen = firstSeen;
            return this;
        }

        /**
         * Form.
         */
        public Builder form(String form) {
            this.form = form;
            return this;
        }

        /**
         * Id.
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * IdentityIdentifiers.
         */
        public Builder identityIdentifiers(IdentityIdentifiers identityIdentifiers) {
            this.identityIdentifiers = identityIdentifiers;
            return this;
        }

        /**
         * InstallPath.
         */
        public Builder installPath(String installPath) {
            this.installPath = installPath;
            return this;
        }

        /**
         * InstanceLocalId.
         */
        public Builder instanceLocalId(String instanceLocalId) {
            this.instanceLocalId = instanceLocalId;
            return this;
        }

        /**
         * LastCheckTime.
         */
        public Builder lastCheckTime(String lastCheckTime) {
            this.lastCheckTime = lastCheckTime;
            return this;
        }

        /**
         * LastDetectTaskId.
         */
        public Builder lastDetectTaskId(String lastDetectTaskId) {
            this.lastDetectTaskId = lastDetectTaskId;
            return this;
        }

        /**
         * LastSeen.
         */
        public Builder lastSeen(String lastSeen) {
            this.lastSeen = lastSeen;
            return this;
        }

        /**
         * MatchedRules.
         */
        public Builder matchedRules(java.util.List<String> matchedRules) {
            this.matchedRules = matchedRules;
            return this;
        }

        /**
         * McpId.
         */
        public Builder mcpId(String mcpId) {
            this.mcpId = mcpId;
            return this;
        }

        /**
         * ProductCode.
         */
        public Builder productCode(String productCode) {
            this.productCode = productCode;
            return this;
        }

        /**
         * ProviderId.
         */
        public Builder providerId(String providerId) {
            this.providerId = providerId;
            return this;
        }

        /**
         * ProviderName.
         */
        public Builder providerName(String providerName) {
            this.providerName = providerName;
            return this;
        }

        /**
         * ProviderNameCn.
         */
        public Builder providerNameCn(String providerNameCn) {
            this.providerNameCn = providerNameCn;
            return this;
        }

        /**
         * ProviderNameEn.
         */
        public Builder providerNameEn(String providerNameEn) {
            this.providerNameEn = providerNameEn;
            return this;
        }

        /**
         * ProviderType.
         */
        public Builder providerType(String providerType) {
            this.providerType = providerType;
            return this;
        }

        /**
         * RecognitionEvidence.
         */
        public Builder recognitionEvidence(RecognitionEvidence recognitionEvidence) {
            this.recognitionEvidence = recognitionEvidence;
            return this;
        }

        /**
         * RecognitionStatus.
         */
        public Builder recognitionStatus(String recognitionStatus) {
            this.recognitionStatus = recognitionStatus;
            return this;
        }

        /**
         * RiskInfo.
         */
        public Builder riskInfo(RiskInfo riskInfo) {
            this.riskInfo = riskInfo;
            return this;
        }

        /**
         * RiskLevel.
         */
        public Builder riskLevel(String riskLevel) {
            this.riskLevel = riskLevel;
            return this;
        }

        /**
         * ScanId.
         */
        public Builder scanId(String scanId) {
            this.scanId = scanId;
            return this;
        }

        /**
         * SourceType.
         */
        public Builder sourceType(String sourceType) {
            this.sourceType = sourceType;
            return this;
        }

        /**
         * StandardSha256.
         */
        public Builder standardSha256(String standardSha256) {
            this.standardSha256 = standardSha256;
            return this;
        }

        /**
         * Transport.
         */
        public Builder transport(String transport) {
            this.transport = transport;
            return this;
        }

        /**
         * Vendor.
         */
        public Builder vendor(Integer vendor) {
            this.vendor = vendor;
            return this;
        }

        /**
         * Version.
         */
        public Builder version(String version) {
            this.version = version;
            return this;
        }

        public TypedAIAsset build() {
            return new TypedAIAsset(this);
        } 

    } 

    /**
     * 
     * {@link TypedAIAsset} extends {@link TeaModel}
     *
     * <p>TypedAIAsset</p>
     */
    public static class PeProductIdentity extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("company_name")
        private String companyName;

        @com.aliyun.core.annotation.NameInMap("product_name")
        private String productName;

        private PeProductIdentity(Builder builder) {
            this.companyName = builder.companyName;
            this.productName = builder.productName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PeProductIdentity create() {
            return builder().build();
        }

        /**
         * @return companyName
         */
        public String getCompanyName() {
            return this.companyName;
        }

        /**
         * @return productName
         */
        public String getProductName() {
            return this.productName;
        }

        public static final class Builder {
            private String companyName; 
            private String productName; 

            private Builder() {
            } 

            private Builder(PeProductIdentity model) {
                this.companyName = model.companyName;
                this.productName = model.productName;
            } 

            /**
             * company_name.
             */
            public Builder companyName(String companyName) {
                this.companyName = companyName;
                return this;
            }

            /**
             * product_name.
             */
            public Builder productName(String productName) {
                this.productName = productName;
                return this;
            }

            public PeProductIdentity build() {
                return new PeProductIdentity(this);
            } 

        } 

    }
    /**
     * 
     * {@link TypedAIAsset} extends {@link TeaModel}
     *
     * <p>TypedAIAsset</p>
     */
    public static class WindowsAppxIdentity extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("publisher")
        private String publisher;

        private WindowsAppxIdentity(Builder builder) {
            this.name = builder.name;
            this.publisher = builder.publisher;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static WindowsAppxIdentity create() {
            return builder().build();
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return publisher
         */
        public String getPublisher() {
            return this.publisher;
        }

        public static final class Builder {
            private String name; 
            private String publisher; 

            private Builder() {
            } 

            private Builder(WindowsAppxIdentity model) {
                this.name = model.name;
                this.publisher = model.publisher;
            } 

            /**
             * name.
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * publisher.
             */
            public Builder publisher(String publisher) {
                this.publisher = publisher;
                return this;
            }

            public WindowsAppxIdentity build() {
                return new WindowsAppxIdentity(this);
            } 

        } 

    }
    /**
     * 
     * {@link TypedAIAsset} extends {@link TeaModel}
     *
     * <p>TypedAIAsset</p>
     */
    public static class IdentityIdentifiers extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("desktop_manifest_name")
        private java.util.List<String> desktopManifestName;

        @com.aliyun.core.annotation.NameInMap("jetbrains_plugin_id")
        private java.util.List<String> jetbrainsPluginId;

        @com.aliyun.core.annotation.NameInMap("macos_bundle_id")
        private java.util.List<String> macosBundleId;

        @com.aliyun.core.annotation.NameInMap("npm_package")
        private java.util.List<String> npmPackage;

        @com.aliyun.core.annotation.NameInMap("pe_product_identity")
        private java.util.List<PeProductIdentity> peProductIdentity;

        @com.aliyun.core.annotation.NameInMap("pypi_package")
        private java.util.List<String> pypiPackage;

        @com.aliyun.core.annotation.NameInMap("vscode_extension_id")
        private java.util.List<String> vscodeExtensionId;

        @com.aliyun.core.annotation.NameInMap("windows_appx_identity")
        private java.util.List<WindowsAppxIdentity> windowsAppxIdentity;

        @com.aliyun.core.annotation.NameInMap("windows_package_family_name")
        private java.util.List<String> windowsPackageFamilyName;

        private IdentityIdentifiers(Builder builder) {
            this.desktopManifestName = builder.desktopManifestName;
            this.jetbrainsPluginId = builder.jetbrainsPluginId;
            this.macosBundleId = builder.macosBundleId;
            this.npmPackage = builder.npmPackage;
            this.peProductIdentity = builder.peProductIdentity;
            this.pypiPackage = builder.pypiPackage;
            this.vscodeExtensionId = builder.vscodeExtensionId;
            this.windowsAppxIdentity = builder.windowsAppxIdentity;
            this.windowsPackageFamilyName = builder.windowsPackageFamilyName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static IdentityIdentifiers create() {
            return builder().build();
        }

        /**
         * @return desktopManifestName
         */
        public java.util.List<String> getDesktopManifestName() {
            return this.desktopManifestName;
        }

        /**
         * @return jetbrainsPluginId
         */
        public java.util.List<String> getJetbrainsPluginId() {
            return this.jetbrainsPluginId;
        }

        /**
         * @return macosBundleId
         */
        public java.util.List<String> getMacosBundleId() {
            return this.macosBundleId;
        }

        /**
         * @return npmPackage
         */
        public java.util.List<String> getNpmPackage() {
            return this.npmPackage;
        }

        /**
         * @return peProductIdentity
         */
        public java.util.List<PeProductIdentity> getPeProductIdentity() {
            return this.peProductIdentity;
        }

        /**
         * @return pypiPackage
         */
        public java.util.List<String> getPypiPackage() {
            return this.pypiPackage;
        }

        /**
         * @return vscodeExtensionId
         */
        public java.util.List<String> getVscodeExtensionId() {
            return this.vscodeExtensionId;
        }

        /**
         * @return windowsAppxIdentity
         */
        public java.util.List<WindowsAppxIdentity> getWindowsAppxIdentity() {
            return this.windowsAppxIdentity;
        }

        /**
         * @return windowsPackageFamilyName
         */
        public java.util.List<String> getWindowsPackageFamilyName() {
            return this.windowsPackageFamilyName;
        }

        public static final class Builder {
            private java.util.List<String> desktopManifestName; 
            private java.util.List<String> jetbrainsPluginId; 
            private java.util.List<String> macosBundleId; 
            private java.util.List<String> npmPackage; 
            private java.util.List<PeProductIdentity> peProductIdentity; 
            private java.util.List<String> pypiPackage; 
            private java.util.List<String> vscodeExtensionId; 
            private java.util.List<WindowsAppxIdentity> windowsAppxIdentity; 
            private java.util.List<String> windowsPackageFamilyName; 

            private Builder() {
            } 

            private Builder(IdentityIdentifiers model) {
                this.desktopManifestName = model.desktopManifestName;
                this.jetbrainsPluginId = model.jetbrainsPluginId;
                this.macosBundleId = model.macosBundleId;
                this.npmPackage = model.npmPackage;
                this.peProductIdentity = model.peProductIdentity;
                this.pypiPackage = model.pypiPackage;
                this.vscodeExtensionId = model.vscodeExtensionId;
                this.windowsAppxIdentity = model.windowsAppxIdentity;
                this.windowsPackageFamilyName = model.windowsPackageFamilyName;
            } 

            /**
             * desktop_manifest_name.
             */
            public Builder desktopManifestName(java.util.List<String> desktopManifestName) {
                this.desktopManifestName = desktopManifestName;
                return this;
            }

            /**
             * jetbrains_plugin_id.
             */
            public Builder jetbrainsPluginId(java.util.List<String> jetbrainsPluginId) {
                this.jetbrainsPluginId = jetbrainsPluginId;
                return this;
            }

            /**
             * macos_bundle_id.
             */
            public Builder macosBundleId(java.util.List<String> macosBundleId) {
                this.macosBundleId = macosBundleId;
                return this;
            }

            /**
             * npm_package.
             */
            public Builder npmPackage(java.util.List<String> npmPackage) {
                this.npmPackage = npmPackage;
                return this;
            }

            /**
             * pe_product_identity.
             */
            public Builder peProductIdentity(java.util.List<PeProductIdentity> peProductIdentity) {
                this.peProductIdentity = peProductIdentity;
                return this;
            }

            /**
             * pypi_package.
             */
            public Builder pypiPackage(java.util.List<String> pypiPackage) {
                this.pypiPackage = pypiPackage;
                return this;
            }

            /**
             * vscode_extension_id.
             */
            public Builder vscodeExtensionId(java.util.List<String> vscodeExtensionId) {
                this.vscodeExtensionId = vscodeExtensionId;
                return this;
            }

            /**
             * windows_appx_identity.
             */
            public Builder windowsAppxIdentity(java.util.List<WindowsAppxIdentity> windowsAppxIdentity) {
                this.windowsAppxIdentity = windowsAppxIdentity;
                return this;
            }

            /**
             * windows_package_family_name.
             */
            public Builder windowsPackageFamilyName(java.util.List<String> windowsPackageFamilyName) {
                this.windowsPackageFamilyName = windowsPackageFamilyName;
                return this;
            }

            public IdentityIdentifiers build() {
                return new IdentityIdentifiers(this);
            } 

        } 

    }
    /**
     * 
     * {@link TypedAIAsset} extends {@link TeaModel}
     *
     * <p>TypedAIAsset</p>
     */
    public static class AgentDeclaration extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("content")
        private String content;

        @com.aliyun.core.annotation.NameInMap("source_path")
        private String sourcePath;

        private AgentDeclaration(Builder builder) {
            this.content = builder.content;
            this.sourcePath = builder.sourcePath;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AgentDeclaration create() {
            return builder().build();
        }

        /**
         * @return content
         */
        public String getContent() {
            return this.content;
        }

        /**
         * @return sourcePath
         */
        public String getSourcePath() {
            return this.sourcePath;
        }

        public static final class Builder {
            private String content; 
            private String sourcePath; 

            private Builder() {
            } 

            private Builder(AgentDeclaration model) {
                this.content = model.content;
                this.sourcePath = model.sourcePath;
            } 

            /**
             * content.
             */
            public Builder content(String content) {
                this.content = content;
                return this;
            }

            /**
             * source_path.
             */
            public Builder sourcePath(String sourcePath) {
                this.sourcePath = sourcePath;
                return this;
            }

            public AgentDeclaration build() {
                return new AgentDeclaration(this);
            } 

        } 

    }
    /**
     * 
     * {@link TypedAIAsset} extends {@link TeaModel}
     *
     * <p>TypedAIAsset</p>
     */
    public static class AutonomousExecution extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("content")
        private String content;

        @com.aliyun.core.annotation.NameInMap("source_path")
        private String sourcePath;

        private AutonomousExecution(Builder builder) {
            this.content = builder.content;
            this.sourcePath = builder.sourcePath;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AutonomousExecution create() {
            return builder().build();
        }

        /**
         * @return content
         */
        public String getContent() {
            return this.content;
        }

        /**
         * @return sourcePath
         */
        public String getSourcePath() {
            return this.sourcePath;
        }

        public static final class Builder {
            private String content; 
            private String sourcePath; 

            private Builder() {
            } 

            private Builder(AutonomousExecution model) {
                this.content = model.content;
                this.sourcePath = model.sourcePath;
            } 

            /**
             * content.
             */
            public Builder content(String content) {
                this.content = content;
                return this;
            }

            /**
             * source_path.
             */
            public Builder sourcePath(String sourcePath) {
                this.sourcePath = sourcePath;
                return this;
            }

            public AutonomousExecution build() {
                return new AutonomousExecution(this);
            } 

        } 

    }
    /**
     * 
     * {@link TypedAIAsset} extends {@link TeaModel}
     *
     * <p>TypedAIAsset</p>
     */
    public static class ModelCall extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("content")
        private String content;

        @com.aliyun.core.annotation.NameInMap("source_path")
        private String sourcePath;

        private ModelCall(Builder builder) {
            this.content = builder.content;
            this.sourcePath = builder.sourcePath;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ModelCall create() {
            return builder().build();
        }

        /**
         * @return content
         */
        public String getContent() {
            return this.content;
        }

        /**
         * @return sourcePath
         */
        public String getSourcePath() {
            return this.sourcePath;
        }

        public static final class Builder {
            private String content; 
            private String sourcePath; 

            private Builder() {
            } 

            private Builder(ModelCall model) {
                this.content = model.content;
                this.sourcePath = model.sourcePath;
            } 

            /**
             * content.
             */
            public Builder content(String content) {
                this.content = content;
                return this;
            }

            /**
             * source_path.
             */
            public Builder sourcePath(String sourcePath) {
                this.sourcePath = sourcePath;
                return this;
            }

            public ModelCall build() {
                return new ModelCall(this);
            } 

        } 

    }
    /**
     * 
     * {@link TypedAIAsset} extends {@link TeaModel}
     *
     * <p>TypedAIAsset</p>
     */
    public static class StateManagement extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("content")
        private String content;

        @com.aliyun.core.annotation.NameInMap("source_path")
        private String sourcePath;

        private StateManagement(Builder builder) {
            this.content = builder.content;
            this.sourcePath = builder.sourcePath;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static StateManagement create() {
            return builder().build();
        }

        /**
         * @return content
         */
        public String getContent() {
            return this.content;
        }

        /**
         * @return sourcePath
         */
        public String getSourcePath() {
            return this.sourcePath;
        }

        public static final class Builder {
            private String content; 
            private String sourcePath; 

            private Builder() {
            } 

            private Builder(StateManagement model) {
                this.content = model.content;
                this.sourcePath = model.sourcePath;
            } 

            /**
             * content.
             */
            public Builder content(String content) {
                this.content = content;
                return this;
            }

            /**
             * source_path.
             */
            public Builder sourcePath(String sourcePath) {
                this.sourcePath = sourcePath;
                return this;
            }

            public StateManagement build() {
                return new StateManagement(this);
            } 

        } 

    }
    /**
     * 
     * {@link TypedAIAsset} extends {@link TeaModel}
     *
     * <p>TypedAIAsset</p>
     */
    public static class ToolCall extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("content")
        private String content;

        @com.aliyun.core.annotation.NameInMap("source_path")
        private String sourcePath;

        private ToolCall(Builder builder) {
            this.content = builder.content;
            this.sourcePath = builder.sourcePath;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ToolCall create() {
            return builder().build();
        }

        /**
         * @return content
         */
        public String getContent() {
            return this.content;
        }

        /**
         * @return sourcePath
         */
        public String getSourcePath() {
            return this.sourcePath;
        }

        public static final class Builder {
            private String content; 
            private String sourcePath; 

            private Builder() {
            } 

            private Builder(ToolCall model) {
                this.content = model.content;
                this.sourcePath = model.sourcePath;
            } 

            /**
             * content.
             */
            public Builder content(String content) {
                this.content = content;
                return this;
            }

            /**
             * source_path.
             */
            public Builder sourcePath(String sourcePath) {
                this.sourcePath = sourcePath;
                return this;
            }

            public ToolCall build() {
                return new ToolCall(this);
            } 

        } 

    }
    /**
     * 
     * {@link TypedAIAsset} extends {@link TeaModel}
     *
     * <p>TypedAIAsset</p>
     */
    public static class RecognitionEvidence extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("agent_declaration")
        private java.util.List<AgentDeclaration> agentDeclaration;

        @com.aliyun.core.annotation.NameInMap("autonomous_execution")
        private java.util.List<AutonomousExecution> autonomousExecution;

        @com.aliyun.core.annotation.NameInMap("model_call")
        private java.util.List<ModelCall> modelCall;

        @com.aliyun.core.annotation.NameInMap("state_management")
        private java.util.List<StateManagement> stateManagement;

        @com.aliyun.core.annotation.NameInMap("tool_call")
        private java.util.List<ToolCall> toolCall;

        private RecognitionEvidence(Builder builder) {
            this.agentDeclaration = builder.agentDeclaration;
            this.autonomousExecution = builder.autonomousExecution;
            this.modelCall = builder.modelCall;
            this.stateManagement = builder.stateManagement;
            this.toolCall = builder.toolCall;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RecognitionEvidence create() {
            return builder().build();
        }

        /**
         * @return agentDeclaration
         */
        public java.util.List<AgentDeclaration> getAgentDeclaration() {
            return this.agentDeclaration;
        }

        /**
         * @return autonomousExecution
         */
        public java.util.List<AutonomousExecution> getAutonomousExecution() {
            return this.autonomousExecution;
        }

        /**
         * @return modelCall
         */
        public java.util.List<ModelCall> getModelCall() {
            return this.modelCall;
        }

        /**
         * @return stateManagement
         */
        public java.util.List<StateManagement> getStateManagement() {
            return this.stateManagement;
        }

        /**
         * @return toolCall
         */
        public java.util.List<ToolCall> getToolCall() {
            return this.toolCall;
        }

        public static final class Builder {
            private java.util.List<AgentDeclaration> agentDeclaration; 
            private java.util.List<AutonomousExecution> autonomousExecution; 
            private java.util.List<ModelCall> modelCall; 
            private java.util.List<StateManagement> stateManagement; 
            private java.util.List<ToolCall> toolCall; 

            private Builder() {
            } 

            private Builder(RecognitionEvidence model) {
                this.agentDeclaration = model.agentDeclaration;
                this.autonomousExecution = model.autonomousExecution;
                this.modelCall = model.modelCall;
                this.stateManagement = model.stateManagement;
                this.toolCall = model.toolCall;
            } 

            /**
             * agent_declaration.
             */
            public Builder agentDeclaration(java.util.List<AgentDeclaration> agentDeclaration) {
                this.agentDeclaration = agentDeclaration;
                return this;
            }

            /**
             * autonomous_execution.
             */
            public Builder autonomousExecution(java.util.List<AutonomousExecution> autonomousExecution) {
                this.autonomousExecution = autonomousExecution;
                return this;
            }

            /**
             * model_call.
             */
            public Builder modelCall(java.util.List<ModelCall> modelCall) {
                this.modelCall = modelCall;
                return this;
            }

            /**
             * state_management.
             */
            public Builder stateManagement(java.util.List<StateManagement> stateManagement) {
                this.stateManagement = stateManagement;
                return this;
            }

            /**
             * tool_call.
             */
            public Builder toolCall(java.util.List<ToolCall> toolCall) {
                this.toolCall = toolCall;
                return this;
            }

            public RecognitionEvidence build() {
                return new RecognitionEvidence(this);
            } 

        } 

    }
    /**
     * 
     * {@link TypedAIAsset} extends {@link TeaModel}
     *
     * <p>TypedAIAsset</p>
     */
    public static class RiskInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("highRiskCnt")
        private Long highRiskCnt;

        @com.aliyun.core.annotation.NameInMap("lowRiskCnt")
        private Long lowRiskCnt;

        @com.aliyun.core.annotation.NameInMap("mediumRiskCnt")
        private Long mediumRiskCnt;

        private RiskInfo(Builder builder) {
            this.highRiskCnt = builder.highRiskCnt;
            this.lowRiskCnt = builder.lowRiskCnt;
            this.mediumRiskCnt = builder.mediumRiskCnt;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RiskInfo create() {
            return builder().build();
        }

        /**
         * @return highRiskCnt
         */
        public Long getHighRiskCnt() {
            return this.highRiskCnt;
        }

        /**
         * @return lowRiskCnt
         */
        public Long getLowRiskCnt() {
            return this.lowRiskCnt;
        }

        /**
         * @return mediumRiskCnt
         */
        public Long getMediumRiskCnt() {
            return this.mediumRiskCnt;
        }

        public static final class Builder {
            private Long highRiskCnt; 
            private Long lowRiskCnt; 
            private Long mediumRiskCnt; 

            private Builder() {
            } 

            private Builder(RiskInfo model) {
                this.highRiskCnt = model.highRiskCnt;
                this.lowRiskCnt = model.lowRiskCnt;
                this.mediumRiskCnt = model.mediumRiskCnt;
            } 

            /**
             * highRiskCnt.
             */
            public Builder highRiskCnt(Long highRiskCnt) {
                this.highRiskCnt = highRiskCnt;
                return this;
            }

            /**
             * lowRiskCnt.
             */
            public Builder lowRiskCnt(Long lowRiskCnt) {
                this.lowRiskCnt = lowRiskCnt;
                return this;
            }

            /**
             * mediumRiskCnt.
             */
            public Builder mediumRiskCnt(Long mediumRiskCnt) {
                this.mediumRiskCnt = mediumRiskCnt;
                return this;
            }

            public RiskInfo build() {
                return new RiskInfo(this);
            } 

        } 

    }
}
