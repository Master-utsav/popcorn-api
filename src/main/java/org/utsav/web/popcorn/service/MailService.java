package org.utsav.web.popcorn.service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.utsav.web.popcorn.exception.service.MailServiceException;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
public class MailService {

    @Autowired
    private JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String fromEmail;

    @Async
    public void sendSimpleMail(String to, String subject, String body)  {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(fromEmail);
            message.setTo(to);
            message.setSubject(subject);
            message.setText(body);
            mailSender.send(message);
    }

    @Async
    public void sendHtmlMail(String to, String subject, String htmlBody) throws MessagingException {
            MimeMessage mimeMessage = mailSender.createMimeMessage();
        try {
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true, "UTF-8");
            helper.setFrom(fromEmail);
            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(htmlBody, true);
            mailSender.send(mimeMessage);
        } catch (MailServiceException e) {
            throw new MailServiceException(e.getMessage());
        }
    }

    @Async
    public void sendWelcomeMail(String to, String userName) {
        String subject = "Welcome to PopCorn!";
        String html = buildWelcomeMailHtml(userName);
        try {
            sendHtmlMail(to, subject, html);
        } catch (MailServiceException e) {
            throw new MailServiceException(e.getMessage());
        } catch (MessagingException e) {
            throw new RuntimeException(e);
        }

    }

    @Async
    public void sendLoginMail(String to, String userName) {
        String subject = "Welcome back to PopCorn";
        String loginTime = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("dd MMM yyyy, hh:mm a"));
        String html = buildLoginMailHtml(userName, loginTime);
        try {
            sendHtmlMail(to, subject, html);
        } catch (MailServiceException | MessagingException e) {
            throw new MailServiceException(e.getMessage());
        }
    }

    private String buildWelcomeMailHtml(String userName) {
        return """
                <!DOCTYPE html>
                <html lang="en">
                <head>
                  <meta charset="UTF-8" />
                  <meta name="viewport" content="width=device-width, initial-scale=1.0" />
                  <title>Welcome to PopCorn</title>
                </head>
                <body style="margin:0; padding:0; background-color:#141414; font-family:'Helvetica Neue', Helvetica, Arial, sans-serif; color:#ffffff;">
                  <table role="presentation" width="100%%" cellspacing="0" cellpadding="0" border="0" style="background-color:#141414; padding:40px 16px;">
                    <tr>
                      <td align="center">
                        <table role="presentation" width="100%%" cellspacing="0" cellpadding="0" border="0" style="max-width:560px; background-color:#181818; border:1px solid #333333; border-radius:8px; overflow:hidden;">

                          <!-- Top Netflix Red Accent Bar -->
                          <tr>
                            <td style="height:4px; background-color:#e50914; font-size:0; line-height:0;">&nbsp;</td>
                          </tr>

                          <!-- Brand Header -->
                          <tr>
                            <td align="center" style="padding:36px 32px 16px 32px;">
                              <div style="font-family:'Bebas Neue', Impact, 'Arial Narrow', sans-serif; font-size:36px; font-weight:900; letter-spacing:0.06em; color:#e50914; text-transform:uppercase;">
                                &#127871; PopCorn
                              </div>
                              <div style="margin-top:8px; display:inline-block; padding:5px 12px; border-radius:4px; background-color:#232323; border:1px solid #333333; color:#b3b3b3; font-size:11px; font-weight:600; letter-spacing:0.14em; text-transform:uppercase;">
                                Unlimited movies &middot; Endless popcorn
                              </div>
                            </td>
                          </tr>

                          <!-- Main Content -->
                          <tr>
                            <td style="padding:16px 32px 32px 32px; text-align:center;">
                              <h2 style="margin:0 0 12px 0; font-size:24px; font-weight:700; color:#ffffff;">
                                Welcome to PopCorn, %s!
                              </h2>
                              <p style="margin:0 0 28px 0; font-size:15px; line-height:1.6; color:#b3b3b3;">
                                Your account is ready. Browse top-rated titles, explore every genre, and start building your personal watch list.
                              </p>

                              <!-- Feature Strip -->
                              <table role="presentation" width="100%%" cellspacing="0" cellpadding="0" border="0" style="background-color:#232323; border:1px solid #333333; border-radius:6px; margin-bottom:28px;">
                                <tr>
                                  <td style="padding:14px 18px; text-align:left; font-size:13px; color:#b3b3b3; line-height:1.8;">
                                    <div><span style="color:#46d369; font-weight:700;">&#10003;</span>&nbsp;&nbsp;Browse Top 10 &amp; New Releases</div>
                                    <div><span style="color:#46d369; font-weight:700;">&#10003;</span>&nbsp;&nbsp;Filter movies across every genre</div>
                                    <div><span style="color:#46d369; font-weight:700;">&#10003;</span>&nbsp;&nbsp;Save favorites to My List</div>
                                  </td>
                                </tr>
                              </table>

                              <!-- CTA Button -->
                              <a href="http://localhost:3000/browse"
                                 style="display:inline-block; background-color:#e50914; color:#ffffff; text-decoration:none; font-size:15px; font-weight:700; padding:13px 32px; border-radius:4px; letter-spacing:0.02em;">
                                Start Watching &rarr;
                              </a>
                            </td>
                          </tr>

                          <!-- Divider -->
                          <tr>
                            <td style="padding:0 32px;">
                              <div style="height:1px; background-color:#333333;"></div>
                            </td>
                          </tr>

                          <!-- Footer -->
                          <tr>
                            <td style="padding:20px 32px 28px 32px; text-align:center; font-size:12px; line-height:1.6; color:#808080;">
                              <p style="margin:0 0 6px 0;">
                                You received this email because you created a PopCorn account.
                              </p>
                              <p style="margin:0; font-size:11px; color:#808080; letter-spacing:0.08em;">
                                &copy; 2026 POPCORN &middot; ALL RIGHTS RESERVED
                              </p>
                            </td>
                          </tr>

                        </table>
                      </td>
                    </tr>
                  </table>
                </body>
                </html>
                """.formatted(userName);
    }

    private String buildLoginMailHtml(String userName, String loginTime) {
        return """
                <!DOCTYPE html>
                <html lang="en">
                <head>
                  <meta charset="UTF-8" />
                  <meta name="viewport" content="width=device-width, initial-scale=1.0" />
                  <title>Welcome back to PopCorn</title>
                </head>
                <body style="margin:0; padding:0; background-color:#141414; font-family:'Helvetica Neue', Helvetica, Arial, sans-serif; color:#ffffff;">
                  <table role="presentation" width="100%%" cellspacing="0" cellpadding="0" border="0" style="background-color:#141414; padding:40px 16px;">
                    <tr>
                      <td align="center">
                        <table role="presentation" width="100%%" cellspacing="0" cellpadding="0" border="0" style="max-width:560px; background-color:#181818; border:1px solid #333333; border-radius:8px; overflow:hidden;">

                          <!-- Top Netflix Red Accent Bar -->
                          <tr>
                            <td style="height:4px; background-color:#e50914; font-size:0; line-height:0;">&nbsp;</td>
                          </tr>

                          <!-- Brand Header -->
                          <tr>
                            <td align="center" style="padding:36px 32px 16px 32px;">
                              <div style="font-family:'Bebas Neue', Impact, 'Arial Narrow', sans-serif; font-size:36px; font-weight:900; letter-spacing:0.06em; color:#e50914; text-transform:uppercase;">
                                &#127871; PopCorn
                              </div>
                              <div style="margin-top:8px; display:inline-block; padding:5px 12px; border-radius:4px; background-color:#232323; border:1px solid #333333; color:#b3b3b3; font-size:11px; font-weight:600; letter-spacing:0.14em; text-transform:uppercase;">
                                New Sign-In Detected
                              </div>
                            </td>
                          </tr>

                          <!-- Main Content -->
                          <tr>
                            <td style="padding:16px 32px 32px 32px; text-align:center;">
                              <h2 style="margin:0 0 12px 0; font-size:24px; font-weight:700; color:#ffffff;">
                                Welcome back, %s!
                              </h2>
                              <p style="margin:0 0 24px 0; font-size:15px; line-height:1.6; color:#b3b3b3;">
                                You have successfully signed in to your PopCorn account. Your watch list, top picks, and latest releases are ready whenever you are.
                              </p>

                              <!-- Login Details Box -->
                              <table role="presentation" width="100%%" cellspacing="0" cellpadding="0" border="0" style="background-color:#232323; border:1px solid #333333; border-left:3px solid #e50914; border-radius:6px; margin-bottom:28px;">
                                <tr>
                                  <td style="padding:14px 18px; text-align:left; font-size:12px; color:#b3b3b3; font-family:Menlo, Consolas, monospace;">
                                    <div style="margin-bottom:6px;">
                                      <span style="color:#46d369; font-weight:700;">STATUS:</span> Signed in successfully
                                    </div>
                                    <div>
                                      <span style="color:#e50914; font-weight:700;">TIME:</span> %s
                                    </div>
                                  </td>
                                </tr>
                              </table>

                              <!-- CTA Button -->
                              <a href="http://localhost:3000/movies"
                                 style="display:inline-block; background-color:#e50914; color:#ffffff; text-decoration:none; font-size:15px; font-weight:700; padding:13px 32px; border-radius:4px; letter-spacing:0.02em;">
                                Explore Movies &rarr;
                              </a>
                            </td>
                          </tr>

                          <!-- Divider -->
                          <tr>
                            <td style="padding:0 32px;">
                              <div style="height:1px; background-color:#333333;"></div>
                            </td>
                          </tr>

                          <!-- Footer -->
                          <tr>
                            <td style="padding:20px 32px 28px 32px; text-align:center; font-size:12px; line-height:1.6; color:#808080;">
                              <p style="margin:0 0 6px 0;">
                                If this wasn&apos;t you, please update your password in your account settings immediately.
                              </p>
                              <p style="margin:0; font-size:11px; color:#808080; letter-spacing:0.08em;">
                                &copy; 2026 POPCORN &middot; ALL RIGHTS RESERVED
                              </p>
                            </td>
                          </tr>

                        </table>
                      </td>
                    </tr>
                  </table>
                </body>
                </html>
                """.formatted(userName, loginTime);
    }
}