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
 * {@link DescribeImageSensitiveFileListRequest} extends {@link RequestModel}
 *
 * <p>DescribeImageSensitiveFileListRequest</p>
 */
public class DescribeImageSensitiveFileListRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Criteria")
    private String criteria;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CriteriaType")
    private String criteriaType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CurrentPage")
    private Integer currentPage;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ImageUuid")
    private String imageUuid;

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
    @com.aliyun.core.annotation.NameInMap("RiskLevel")
    private String riskLevel;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ScanRange")
    private java.util.List<String> scanRange;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SensitiveKeyList")
    private java.util.List<String> sensitiveKeyList;

    private DescribeImageSensitiveFileListRequest(Builder builder) {
        super(builder);
        this.criteria = builder.criteria;
        this.criteriaType = builder.criteriaType;
        this.currentPage = builder.currentPage;
        this.imageUuid = builder.imageUuid;
        this.lang = builder.lang;
        this.pageSize = builder.pageSize;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.riskLevel = builder.riskLevel;
        this.scanRange = builder.scanRange;
        this.sensitiveKeyList = builder.sensitiveKeyList;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeImageSensitiveFileListRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return criteria
     */
    public String getCriteria() {
        return this.criteria;
    }

    /**
     * @return criteriaType
     */
    public String getCriteriaType() {
        return this.criteriaType;
    }

    /**
     * @return currentPage
     */
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    /**
     * @return imageUuid
     */
    public String getImageUuid() {
        return this.imageUuid;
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
     * @return riskLevel
     */
    public String getRiskLevel() {
        return this.riskLevel;
    }

    /**
     * @return scanRange
     */
    public java.util.List<String> getScanRange() {
        return this.scanRange;
    }

    /**
     * @return sensitiveKeyList
     */
    public java.util.List<String> getSensitiveKeyList() {
        return this.sensitiveKeyList;
    }

    public static final class Builder extends Request.Builder<DescribeImageSensitiveFileListRequest, Builder> {
        private String criteria; 
        private String criteriaType; 
        private Integer currentPage; 
        private String imageUuid; 
        private String lang; 
        private Integer pageSize; 
        private Long resourceDirectoryAccountId; 
        private String riskLevel; 
        private java.util.List<String> scanRange; 
        private java.util.List<String> sensitiveKeyList; 

        private Builder() {
            super();
        } 

        private Builder(DescribeImageSensitiveFileListRequest request) {
            super(request);
            this.criteria = request.criteria;
            this.criteriaType = request.criteriaType;
            this.currentPage = request.currentPage;
            this.imageUuid = request.imageUuid;
            this.lang = request.lang;
            this.pageSize = request.pageSize;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.riskLevel = request.riskLevel;
            this.scanRange = request.scanRange;
            this.sensitiveKeyList = request.sensitiveKeyList;
        } 

        /**
         * <p>The value that corresponds to the search type.</p>
         * 
         * <strong>example:</strong>
         * <p>Rails Master Key</p>
         */
        public Builder criteria(String criteria) {
            this.putQueryParameter("Criteria", criteria);
            this.criteria = criteria;
            return this;
        }

        /**
         * <p>The search type for sensitive files. Valid values:</p>
         * <ul>
         * <li><p><strong>SensitiveFileKey</strong>: the sensitive file alerting categorization. Valid values:</p>
         * <ul>
         * <li><strong>npm_token</strong>: NPM access token</li>
         * <li><strong>ftp_cfg</strong>: FTP configuration</li>
         * <li><strong>google_oauth_key</strong>: Google OAuth Key</li>
         * <li><strong>planetscale_passwd</strong>: Planetscale password</li>
         * <li><strong>github_ssh_key</strong>: Github SSH key</li>
         * <li><strong>msbuild_publish_profile</strong>: MSBuild publish profile</li>
         * <li><strong>fastly_cdn_token</strong>: Fastly CDN token</li>
         * <li><strong>ssh_private_key</strong>: SSH private key</li>
         * <li><strong>aws_cli</strong>: AWS CLI credentials</li>
         * <li><strong>cpanel_proftpd</strong>: cPanel ProFTPd credentials</li>
         * <li><strong>postgresql_passwd</strong>: PostgreSQL password file</li>
         * <li><strong>discord_client_cred</strong>: Discord client credentials</li>
         * <li><strong>rails_database</strong>: Rails database configuration</li>
         * <li><strong>aws_access_key</strong>: AWS Access Key</li>
         * <li><strong>esmtp_cfg</strong>: ESMTP mail server configuration</li>
         * <li><strong>docker_registry_cfg</strong>: Docker image repository configuration</li>
         * <li><strong>pem</strong>: PEM</li>
         * <li><strong>common_cred</strong>: common credentials</li>
         * <li><strong>sftp_cfg</strong>: SFTP connection configuration</li>
         * <li><strong>grafana_token</strong>: Grafana token</li>
         * <li><strong>slack_token</strong>: Slack Token</li>
         * <li><strong>ec_private_key</strong>: EC private key</li>
         * <li><strong>pypi_token</strong>: PyPI upload token</li>
         * <li><strong>finicity_token</strong>: Finicity platform token</li>
         * <li><strong>k8s_client_key</strong>: Kubernetes client private key</li>
         * <li><strong>git_cfg</strong>: Git configuration</li>
         * <li><strong>django_key</strong>: Django key</li>
         * <li><strong>jenkins_ssh</strong>: Jenkins SSH configuration file</li>
         * <li><strong>openssh_private_key</strong>: OPENSSH private key</li>
         * <li><strong>square_oauth</strong>: Square OAuth credentials</li>
         * <li><strong>typeform_token</strong>: Typeform token</li>
         * <li><strong>common_database_cfg</strong>: common database connection configuration</li>
         * <li><strong>wordpress_database_cfg</strong>: WordPress database configuration</li>
         * <li><strong>googlecloud_api_key</strong>: Google Cloud API Key</li>
         * <li><strong>vscode_sftp</strong>: VSCode SFTP configuration</li>
         * <li><strong>apache_htpasswd</strong>: Apache htpasswd</li>
         * <li><strong>planetscale_token</strong>: Planetscale token</li>
         * <li><strong>contentful_preview_token</strong>: Contentful Preview token</li>
         * <li><strong>php_database_cfg</strong>: PHP application database password</li>
         * <li><strong>atom_remote_sync</strong>: Atom remote synchronization configuration</li>
         * <li><strong>aws_session_token</strong>: AWS session token</li>
         * <li><strong>atom_sftp_cfg</strong>: Atom SFTP configuration</li>
         * <li><strong>asana_client_private_key</strong>: Asana client private key</li>
         * <li><strong>tencentcloud_ak</strong>: third-party cloud SecretId</li>
         * <li><strong>rsa_private_key</strong>: RSA private key</li>
         * <li><strong>github_personal_token</strong>: Github Personal access token</li>
         * <li><strong>pgp</strong>: PGP encrypt file</li>
         * <li><strong>stripe_skpk</strong>: Stripe Secret Key</li>
         * <li><strong>square_token</strong>: Square access token</li>
         * <li><strong>rails_carrierwave</strong>: Rails Carrierwave file upload credentials</li>
         * <li><strong>dbeaver_database_cfg</strong>: DBeaver database configuration</li>
         * <li><strong>robomongo_cred</strong>: Robomongo credentials</li>
         * <li><strong>github_oauth_token</strong>: Github OAuth access token</li>
         * <li><strong>pulumi_token</strong>: Pulumi token</li>
         * <li><strong>ventrilo_voip</strong>: Ventrilo VoIP Server configuration</li>
         * <li><strong>macos_keychain</strong>: macOS Keychain</li>
         * <li><strong>amazon_mws_token</strong>: Amazon MWS Token</li>
         * <li><strong>dynatrace_token</strong>: Dynatrace token</li>
         * <li><strong>java_keystore</strong>: Java KeyStore</li>
         * <li><strong>microsoft_sdf</strong>: Microsoft SQL CE database</li>
         * <li><strong>kubernetes_dashboard_cred</strong>: Kubernetes Dashboard user credentials</li>
         * <li><strong>atlassian_token</strong>: Atlassian token</li>
         * <li><strong>rdp</strong>: Remote Desktop Protocol (RDP) connection</li>
         * <li><strong>mailgun_key</strong>: Mailgun Webhook Signing Key</li>
         * <li><strong>mailchimp_api_key</strong>: Mailchimp API Key</li>
         * <li><strong>netrc_cfg</strong>: .netrc configuration file</li>
         * <li><strong>openvpn_cfg</strong>: OpenVPN client configuration</li>
         * <li><strong>github_refresh_token</strong>: Github Refresh Token</li>
         * <li><strong>salesforce</strong>: Salesforce credentials</li>
         * <li><strong>sendinblue</strong>: Sendinblue token</li>
         * <li><strong>pkcs_private_key</strong>: PKCS#12 key</li>
         * <li><strong>rubyonrails_passwd</strong>: Ruby on Rails password file</li>
         * <li><strong>filezilla_ftp</strong>: FileZilla FTP configuration</li>
         * <li><strong>databricks_token</strong>: Databricks token</li>
         * <li><strong>gitLab_personal_token</strong>: GitLab Personal access token</li>
         * <li><strong>rails_master_key</strong>: Rails Master Key</li>
         * <li><strong>sqlite</strong>: SQLite3/SQLite database</li>
         * <li><strong>firefox_logins</strong>: Firefox logon configuration</li>
         * <li><strong>mailgun_private_token</strong>: Mailgun Private token</li>
         * <li><strong>joomla_cfg</strong>: Joomla configuration</li>
         * <li><strong>hashicorp_terraform_token</strong>: Hashicorp Terraform Token</li>
         * <li><strong>jetbrains_ides</strong>: Jetbrains IDEs configuration</li>
         * <li><strong>heroku_api_key</strong>: Heroku API key</li>
         * <li><strong>messagebird_token</strong>: MessageBird token</li>
         * <li><strong>github_app_token</strong>: Github App Token</li>
         * <li><strong>hashicorp_vault_token</strong>: Hashicorp Vault Token</li>
         * <li><strong>pgp_private_key</strong>: PGP private key</li>
         * <li><strong>sshpasswd</strong>: SSH password</li>
         * <li><strong>huaweicloud_ak</strong>: third-party cloud Secret Access Key</li>
         * <li><strong>aws_s3cmd</strong>: AWS S3cmd configuration</li>
         * <li><strong>php_config</strong>: PHP configuration</li>
         * <li><strong>common_private_key</strong>: common private key types</li>
         * <li><strong>microsoft_mdf</strong>: Microsoft SQL database</li>
         * <li><strong>mediawiki_cfg</strong>: MediaWiki configuration</li>
         * <li><strong>jenkins_cred</strong>: Jenkins credentials</li>
         * <li><strong>rubygems_cred</strong>: Rubygems credentials</li>
         * <li><strong>clojars_token</strong>: Clojars token</li>
         * <li><strong>phoenix_web_passwd</strong>: Phoenix Web credentials</li>
         * <li><strong>puttygen_private_key</strong>: PuTTYgen private key</li>
         * <li><strong>google_oauth_token</strong>: Google OAuth access token</li>
         * <li><strong>rubyonrails_cfg</strong>: Ruby On Rails database configuration</li>
         * <li><strong>lob_api_key</strong>: Lob API Key</li>
         * <li><strong>pkcs_cred</strong>: PKCS#12 certificate</li>
         * <li><strong>otr_private_key</strong>: OTR private key</li>
         * <li><strong>contentful_delivery_token</strong>: Contentful Delivery token</li>
         * <li><strong>digital_ocean_tugboat</strong>: Digital Ocean Tugboat configuration</li>
         * <li><strong>dsa_private_key</strong>: DSA private key</li>
         * <li><strong>rails_app_token</strong>: Rails App token</li>
         * <li><strong>git_cred</strong>: Git user credentials</li>
         * <li><strong>newrelic_api_key</strong>: New Relic User API Key</li>
         * <li><strong>github_hub</strong>: hub configuration that stores Github tokens</li>
         * <li><strong>rubygem</strong>: Rubygem token</li>
         * </ul>
         * </li>
         * <li><p><strong>SensitiveFileName</strong>: the sensitive file alerting type.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>SensitiveFileKey</p>
         */
        public Builder criteriaType(String criteriaType) {
            this.putQueryParameter("CriteriaType", criteriaType);
            this.criteriaType = criteriaType;
            return this;
        }

        /**
         * <p>The page number of the page to return. Minimum value: <strong>1</strong>. Default value: <strong>1</strong>.</p>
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
         * <p>The unique identifier of the image.</p>
         * <blockquote>
         * <p>Call the <a href="~~DescribeGroupedContainerInstances~~">DescribeGroupedContainerInstances</a> operation of Container Registry. You can obtain the unique identifier of the container image from the <strong>ImageUuid</strong> response parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>850613a48999900f48417c7e6e9d****</p>
         */
        public Builder imageUuid(String imageUuid) {
            this.putQueryParameter("ImageUuid", imageUuid);
            this.imageUuid = imageUuid;
            return this;
        }

        /**
         * <p>The language of the content in the request and response. Default value: <strong>zh</strong>. Valid values:</p>
         * <ul>
         * <li><strong>zh</strong>: Chinese</li>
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
         * ResourceDirectoryAccountId.
         */
        public Builder resourceDirectoryAccountId(Long resourceDirectoryAccountId) {
            this.putQueryParameter("ResourceDirectoryAccountId", resourceDirectoryAccountId);
            this.resourceDirectoryAccountId = resourceDirectoryAccountId;
            return this;
        }

        /**
         * <p>The risk level. Valid values:</p>
         * <ul>
         * <li><p><strong>high</strong>: high</p>
         * </li>
         * <li><p><strong>medium</strong>: medium</p>
         * </li>
         * <li><p><strong>low</strong>: low.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>low</p>
         */
        public Builder riskLevel(String riskLevel) {
            this.putQueryParameter("RiskLevel", riskLevel);
            this.riskLevel = riskLevel;
            return this;
        }

        /**
         * <p>The collection of scan scopes. Valid values:</p>
         * <ul>
         * <li><strong>image</strong>: image.</li>
         * <li><strong>container</strong>: container.</li>
         * </ul>
         */
        public Builder scanRange(java.util.List<String> scanRange) {
            String scanRangeShrink = shrink(scanRange, "ScanRange", "json");
            this.putQueryParameter("ScanRange", scanRangeShrink);
            this.scanRange = scanRange;
            return this;
        }

        /**
         * <p>The list of sensitive file keys.</p>
         */
        public Builder sensitiveKeyList(java.util.List<String> sensitiveKeyList) {
            this.putQueryParameter("SensitiveKeyList", sensitiveKeyList);
            this.sensitiveKeyList = sensitiveKeyList;
            return this;
        }

        @Override
        public DescribeImageSensitiveFileListRequest build() {
            return new DescribeImageSensitiveFileListRequest(this);
        } 

    } 

}
