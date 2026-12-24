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
 * {@link OperateCommonOverallConfigRequest} extends {@link RequestModel}
 *
 * <p>OperateCommonOverallConfigRequest</p>
 */
public class OperateCommonOverallConfigRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    @com.aliyun.core.annotation.Validation(maxLength = 64)
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Config")
    @com.aliyun.core.annotation.Validation(required = true)
    private String config;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DryRun")
    private Boolean dryRun;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NoTargetAsOn")
    private Boolean noTargetAsOn;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SourceIp")
    private String sourceIp;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Type")
    @com.aliyun.core.annotation.Validation(required = true)
    private String type;

    private OperateCommonOverallConfigRequest(Builder builder) {
        super(builder);
        this.clientToken = builder.clientToken;
        this.config = builder.config;
        this.dryRun = builder.dryRun;
        this.noTargetAsOn = builder.noTargetAsOn;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.sourceIp = builder.sourceIp;
        this.type = builder.type;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static OperateCommonOverallConfigRequest create() {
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
     * @return config
     */
    public String getConfig() {
        return this.config;
    }

    /**
     * @return dryRun
     */
    public Boolean getDryRun() {
        return this.dryRun;
    }

    /**
     * @return noTargetAsOn
     */
    public Boolean getNoTargetAsOn() {
        return this.noTargetAsOn;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    /**
     * @return sourceIp
     */
    public String getSourceIp() {
        return this.sourceIp;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
    }

    public static final class Builder extends Request.Builder<OperateCommonOverallConfigRequest, Builder> {
        private String clientToken; 
        private String config; 
        private Boolean dryRun; 
        private Boolean noTargetAsOn; 
        private Long resourceDirectoryAccountId; 
        private String sourceIp; 
        private String type; 

        private Builder() {
            super();
        } 

        private Builder(OperateCommonOverallConfigRequest request) {
            super(request);
            this.clientToken = request.clientToken;
            this.config = request.config;
            this.dryRun = request.dryRun;
            this.noTargetAsOn = request.noTargetAsOn;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.sourceIp = request.sourceIp;
            this.type = request.type;
        } 

        /**
         * <p>The client token that is used to ensure the idempotence of the request. Different requests must use different tokens. The token can contain only ASCII characters and cannot exceed 64 characters in length.</p>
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
         * <p>The switch status. Valid values:</p>
         * <ul>
         * <li><strong>on</strong>: enabled</li>
         * <li><strong>off</strong>: disabled</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>on</p>
         */
        public Builder config(String config) {
            this.putQueryParameter("Config", config);
            this.config = config;
            return this;
        }

        /**
         * <p>Specifies whether to only precheck the request. Valid values:</p>
         * <ul>
         * <li>true: Prechecks the request without performing the actual operation.</li>
         * <li>false: Performs the actual operation.</li>
         * </ul>
         */
        public Builder dryRun(Boolean dryRun) {
            this.putQueryParameter("DryRun", dryRun);
            this.dryRun = dryRun;
            return this;
        }

        /**
         * <p>Specifies whether assets need to be configured. Default value: <strong>false</strong>. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: required</li>
         * <li><strong>false</strong>: not required<blockquote>
         * <p>This value takes effect only when <strong>Config</strong> is set to <strong>on</strong>.</p>
         * </blockquote>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder noTargetAsOn(Boolean noTargetAsOn) {
            this.putQueryParameter("NoTargetAsOn", noTargetAsOn);
            this.noTargetAsOn = noTargetAsOn;
            return this;
        }

        /**
         * <p>The ID of the resource folder member accounts (Alibaba Cloud account).</p>
         * <blockquote>
         * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>1766185894104675</p>
         */
        public Builder resourceDirectoryAccountId(Long resourceDirectoryAccountId) {
            this.putQueryParameter("ResourceDirectoryAccountId", resourceDirectoryAccountId);
            this.resourceDirectoryAccountId = resourceDirectoryAccountId;
            return this;
        }

        /**
         * <p>The IP address of the access source.</p>
         * 
         * <strong>example:</strong>
         * <p>223.79.XX.XX</p>
         */
        public Builder sourceIp(String sourceIp) {
            this.putQueryParameter("SourceIp", sourceIp);
            this.sourceIp = sourceIp;
            return this;
        }

        /**
         * <p>The configuration type. Valid values:</p>
         * <ul>
         * <li><strong>kdump_switch</strong>: proactive defense optimization</li>
         * <li><strong>threat_detect</strong>: adaptive threat detection</li>
         * <li><strong>suspicious_aggregation</strong>: alerting associate</li>
         * <li><strong>alidetect</strong>: file detection</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_38857</strong>: high-risk operations executed by Linux entry services</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_50858</strong>: high-risk operations executed by Linux web services</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_50859</strong>: suspicious operations executed by Linux entry services</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_50862</strong>: advanced protection for Linux Cloud Assistant</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_50867</strong>: malicious file implantation in Linux</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_50868</strong>: suspicious file implantation in Linux</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_64025</strong>: command execution by Linux entry services [enhanced pattern]</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_51229</strong>: high-risk operations executed by Windows browser services</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_51230</strong>: suspicious operations executed by Windows entry services</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_51232</strong>: high-risk operations executed by Windows system processes</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_51233</strong>: high-risk operations executed by Windows Java services</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_51234</strong>: high-risk operations executed by Windows Office components</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_51235</strong>: high-risk operations executed by Windows web services</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_52820</strong>: malicious file implantation in Windows</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_52826</strong>: high-risk operations executed by Windows entry services</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_55251</strong>: high-risk operations executed by Windows database services</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_63725</strong>: suspicious script or binary file implantation by Windows entry services</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_3277</strong>: suspicious process startup in Linux</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_50983</strong>: command obfuscation in Linux</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_51200</strong>: malicious file download and execution via Linux command line</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_71131</strong>: suspicious behavior sequences executed by Linux entry services</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_51225</strong>: high-risk command execution by Windows PowerShell</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_51226</strong>: suspicious command execution by Windows PowerShell</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_52821</strong>: suspicious process startup in Windows</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_57242</strong>: malicious command execution in Windows</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_57340</strong>: malicious file download and execution via Windows command line</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_39659</strong>: sensitive registry key protection in Windows</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_52816</strong>: high-risk account manipulation in Windows</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_54365</strong>: service auto-start item creation in Windows</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_54366</strong>: high-risk auto-start item creation in Windows</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_54367</strong>: scheduled node auto-start item creation in Windows</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_54368</strong>: registry auto-start item creation in Windows</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_54369</strong>: WMI auto-start item creation in Windows</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_50869</strong>: unauthorized execution of high-risk commands in Linux</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_53272</strong>: privilege escalation exploiting kernel vulnerabilities in Linux</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_54395</strong>: unauthorized read and write operations on sensitive files in Linux</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_57897</strong>: suspected privilege escalation in Linux</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_52825</strong>: unauthorized execution of high-risk commands in Windows</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_5507</strong>: malicious drivers in Linux</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_50876</strong>: security software evasion in Linux</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_53168</strong>: process debugging in Linux</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_54699</strong>: dynamic-link library hijacking in Linux</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_62981</strong>: security monitoring bypass in Linux</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_52815</strong>: high-risk driver loading in Windows</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_52823</strong>: high-risk ARK tool execution in Windows</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_54373</strong>: security software evasion in Windows</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_54374</strong>: intrusion trace cleanup in Windows</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_54265</strong>: PAM module hijacking in Linux</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_54953</strong>: HashDump attacks in Linux</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_54383</strong>: Mimikatz credential theft in Windows</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_54384</strong>: HashDump attacks in Windows</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_50861</strong>: information probing in Linux</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_52818</strong>: information probing in Windows</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_54034</strong>: internal network scanning in Linux</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_51228</strong>: high-risk lateral movement tools in Windows</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_50870</strong>: reverse shells in Linux</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_50873</strong>: command execution via web shells</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_51236</strong>: reverse shells in Windows</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_50877</strong>: malicious program communication in Linux</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_50884</strong>: suspicious worm script behavior in Linux</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_50885</strong>: malicious script behavior in Linux</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_51201</strong>: ransomware virus in Linux</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_51202</strong>: suspicious ransomware behavior in Linux</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_52827</strong>: ransomware virus in Windows</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_52828</strong>: suspicious ransomware behavior in Windows</li>
         * <li><strong>USER-ENABLE-SWITCH-TYPE_52829</strong>: delete system backups in Windows</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>kdump_switch</p>
         */
        public Builder type(String type) {
            this.putQueryParameter("Type", type);
            this.type = type;
            return this;
        }

        @Override
        public OperateCommonOverallConfigRequest build() {
            return new OperateCommonOverallConfigRequest(this);
        } 

    } 

}
