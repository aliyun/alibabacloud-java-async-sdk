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
 * {@link DescribeCommonOverallConfigListResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeCommonOverallConfigListResponseBody</p>
 */
public class DescribeCommonOverallConfigListResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("OverallList")
    private java.util.List<OverallList> overallList;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private DescribeCommonOverallConfigListResponseBody(Builder builder) {
        this.overallList = builder.overallList;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeCommonOverallConfigListResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return overallList
     */
    public java.util.List<OverallList> getOverallList() {
        return this.overallList;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private java.util.List<OverallList> overallList; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(DescribeCommonOverallConfigListResponseBody model) {
            this.overallList = model.overallList;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The list of configuration information for the main switches.</p>
         */
        public Builder overallList(java.util.List<OverallList> overallList) {
            this.overallList = overallList;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>CE500770-42D3-442E-9DDD-156E0F9F3B45</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public DescribeCommonOverallConfigListResponseBody build() {
            return new DescribeCommonOverallConfigListResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeCommonOverallConfigListResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeCommonOverallConfigListResponseBody</p>
     */
    public static class OverallList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AuthVersionList")
        private java.util.List<String> authVersionList;

        @com.aliyun.core.annotation.NameInMap("Config")
        private String config;

        @com.aliyun.core.annotation.NameInMap("TotalCount")
        private Integer totalCount;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        private OverallList(Builder builder) {
            this.authVersionList = builder.authVersionList;
            this.config = builder.config;
            this.totalCount = builder.totalCount;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static OverallList create() {
            return builder().build();
        }

        /**
         * @return authVersionList
         */
        public java.util.List<String> getAuthVersionList() {
            return this.authVersionList;
        }

        /**
         * @return config
         */
        public String getConfig() {
            return this.config;
        }

        /**
         * @return totalCount
         */
        public Integer getTotalCount() {
            return this.totalCount;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private java.util.List<String> authVersionList; 
            private String config; 
            private Integer totalCount; 
            private String type; 

            private Builder() {
            } 

            private Builder(OverallList model) {
                this.authVersionList = model.authVersionList;
                this.config = model.config;
                this.totalCount = model.totalCount;
                this.type = model.type;
            } 

            /**
             * <p>The list of asset authorization versions.</p>
             */
            public Builder authVersionList(java.util.List<String> authVersionList) {
                this.authVersionList = authVersionList;
                return this;
            }

            /**
             * <p>The switch status. Valid values:</p>
             * <ul>
             * <li><strong>off</strong>: Disabled.</li>
             * <li><strong>on</strong>: Enabled.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>on</p>
             */
            public Builder config(String config) {
                this.config = config;
                return this;
            }

            /**
             * <p>The total number of main switch configurations queried.</p>
             * 
             * <strong>example:</strong>
             * <p>184</p>
             */
            public Builder totalCount(Integer totalCount) {
                this.totalCount = totalCount;
                return this;
            }

            /**
             * <p>The configuration type. Valid values:</p>
             * <ul>
             * <li><strong>kdump_switch</strong>: Proactive defense optimization.</li>
             * <li><strong>threat_detect</strong>: Adaptive threat detection.</li>
             * <li><strong>suspicious_aggregation</strong>: Alerting associate.</li>
             * <li><strong>alidetect</strong>: File detection.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_38857</strong>: High-risk operations executed by Linux entry services.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_50858</strong>: High-risk operations executed by Linux web services.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_50859</strong>: Suspicious operations executed by Linux entry services.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_50862</strong>: Advanced protection for Linux Cloud Assistant.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_50867</strong>: Malicious file implantation in Linux.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_50868</strong>: Suspicious file implantation in Linux.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_64025</strong>: Command execution by Linux entry services [Enhanced pattern].</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_51229</strong>: High-risk operations executed by Windows browser services.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_51230</strong>: Suspicious operations executed by Windows entry services.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_51232</strong>: High-risk operations executed by Windows system processes.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_51233</strong>: High-risk operations executed by Windows Java services.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_51234</strong>: High-risk operations executed by Windows Office components.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_51235</strong>: High-risk operations executed by Windows web services.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_52820</strong>: Malicious file implantation in Windows.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_52826</strong>: High-risk operations executed by Windows entry services.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_55251</strong>: High-risk operations executed by Windows database services.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_63725</strong>: Suspicious script or binary file implantation by Windows entry services.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_3277</strong>: Suspicious process startup in Linux.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_50983</strong>: Command obfuscation in Linux.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_51200</strong>: Malicious file download and execution via Linux command line.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_71131</strong>: Suspicious behavior sequences executed by Linux entry services.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_51225</strong>: High-risk commands executed by Windows PowerShell.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_51226</strong>: Suspicious commands executed by Windows PowerShell.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_52821</strong>: Suspicious process startup in Windows.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_57242</strong>: Malicious command execution in Windows.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_57340</strong>: Malicious file download and execution via Windows command line.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_39659</strong>: Protection of sensitive registry keys in Windows.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_52816</strong>: High-risk account manipulation in Windows.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_54365</strong>: Service auto-start item creation in Windows.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_54366</strong>: High-risk auto-start item creation in Windows.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_54367</strong>: Scheduled node auto-start item creation in Windows.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_54368</strong>: Registry auto-start item creation in Windows.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_54369</strong>: WMI auto-start item creation in Windows.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_50869</strong>: Unauthorized execution of high-risk commands in Linux.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_53272</strong>: Privilege escalation by exploiting kernel vulnerabilities in Linux.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_54395</strong>: Unauthorized reading and writing of sensitive files in Linux.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_57897</strong>: Suspected privilege escalation in Linux.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_52825</strong>: Unauthorized execution of high-risk commands in Windows.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_5507</strong>: Malicious drivers in Linux.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_50876</strong>: Security software evasion in Linux.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_53168</strong>: Process debugging in Linux.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_54699</strong>: Dynamic-link library hijacking in Linux.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_62981</strong>: Security monitoring bypass in Linux.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_52815</strong>: High-risk driver loading in Windows.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_52823</strong>: High-risk ARK tool execution in Windows.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_54373</strong>: Security software evasion in Windows.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_54374</strong>: Intrusion trace clearing in Windows.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_54265</strong>: PAM module hijacking in Linux.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_54953</strong>: HashDump attacks in Linux.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_54383</strong>: MimiKatz credential theft in Windows.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_54384</strong>: HashDump attacks in Windows.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_50861</strong>: Information probing in Linux.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_52818</strong>: Information probing in Windows.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_54034</strong>: Internal network scanning in Linux.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_51228</strong>: High-risk lateral movement tools in Windows.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_50870</strong>: Reverse shells in Linux.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_50873</strong>: Command execution by webshells.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_51236</strong>: Reverse shells in Windows.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_50877</strong>: Malicious program communication in Linux.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_50884</strong>: Suspicious worm script behavior in Linux.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_50885</strong>: Malicious script behavior in Linux.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_51201</strong>: Ransomware virus in Linux.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_51202</strong>: Suspicious ransomware behavior in Linux.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_52827</strong>: Ransomware virus in Windows.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_52828</strong>: Suspicious ransomware behavior in Windows.</li>
             * <li><strong>USER-ENABLE-SWITCH-TYPE_52829</strong>: System backup delete behavior in Windows.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>kdump_switch</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public OverallList build() {
                return new OverallList(this);
            } 

        } 

    }
}
